package infrastructure.db;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import core.domain.Departure;
import core.domain.Journey;
import core.domain.JourneySnapshot;
import core.domain.Leg;
import core.domain.SeatAvailability;
import core.domain.Stop;
import core.dto.JourneyRequest;
import core.port.out.JourneyRepository;
import shared.Mode;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 Persist JourneySnapshot-data i H2 slik at cache kan gjenbrukes mellom kall og restarter.
 */
public class H2JourneyRepository implements JourneyRepository {

    private static final ObjectMapper MAPPER = createMapper();

    @Override
    public void replaceSnapshots(JourneyRequest request, List<JourneySnapshot> snapshots) {
        try (Connection conn = H2ConnectionFactory.getConnection()) {
            conn.setAutoCommit(false);
            deleteExisting(conn, request);
            insertSnapshots(conn, request, snapshots);
            conn.commit();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to persist journey snapshots", e);
        }
    }

    @Override
    public List<JourneySnapshot> findSnapshots(JourneyRequest request) {
        String sql = """
            SELECT trip_id, journey_json, seat_json, fetched_at
            FROM journey_snapshots
            WHERE from_stop_id = ? AND to_stop_id = ? AND arrival_time = ?
            ORDER BY fetched_at DESC
            """;
        List<JourneySnapshot> result = new ArrayList<>();
        try (Connection conn = H2ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, request.getFromStopId());
            ps.setString(2, request.getToStopId());
            ps.setTimestamp(3, Timestamp.valueOf(request.getArrivalTime()));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Journey journey = readJourney(rs.getString("journey_json"));
                    Optional<SeatAvailability> seatAvailability = readSeatAvailability(rs.getString("seat_json"));
                    LocalDateTime fetchedAt = rs.getTimestamp("fetched_at").toLocalDateTime();
                    result.add(new JourneySnapshot(
                            rs.getString("trip_id"),
                            journey,
                            seatAvailability,
                            fetchedAt
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to read journey snapshots", e);
        }
        return result;
    }

    private void deleteExisting(Connection conn, JourneyRequest request) throws SQLException {
        try (PreparedStatement delete = conn.prepareStatement("""
                DELETE FROM journey_snapshots
                WHERE from_stop_id = ? AND to_stop_id = ? AND arrival_time = ?
                """)) {
            delete.setString(1, request.getFromStopId());
            delete.setString(2, request.getToStopId());
            delete.setTimestamp(3, Timestamp.valueOf(request.getArrivalTime()));
            delete.executeUpdate();
        }
    }

    private void insertSnapshots(Connection conn,
                                 JourneyRequest request,
                                 List<JourneySnapshot> snapshots) throws SQLException {
        if (snapshots.isEmpty()) return;

        String sql = """
            INSERT INTO journey_snapshots
                (from_stop_id, to_stop_id, arrival_time, trip_id, journey_json, seat_json, fetched_at)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        try (PreparedStatement insert = conn.prepareStatement(sql)) {
            for (JourneySnapshot snapshot : snapshots) {
                insert.setString(1, request.getFromStopId());
                insert.setString(2, request.getToStopId());
                insert.setTimestamp(3, Timestamp.valueOf(request.getArrivalTime()));
                insert.setString(4, snapshot.tripId());
                insert.setString(5, writeJourney(snapshot.journey()));
                insert.setString(6, writeSeatAvailability(snapshot.seatAvailability()));
                insert.setTimestamp(7, Timestamp.valueOf(snapshot.fetchedAt()));
                insert.addBatch();
            }
            insert.executeBatch();
        }
    }

    private static ObjectMapper createMapper() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return mapper;
    }

    private String writeJourney(Journey journey) {
        StoredJourney stored = StoredJourney.from(journey);
        try {
            return MAPPER.writeValueAsString(stored);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize journey", e);
        }
    }

    private Journey readJourney(String json) {
        try {
            StoredJourney stored = MAPPER.readValue(json, StoredJourney.class);
            return stored.toDomain();
        } catch (Exception e) {
            throw new RuntimeException("Failed to deserialize journey", e);
        }
    }

    private String writeSeatAvailability(Optional<SeatAvailability> seatAvailability) {
        if (seatAvailability.isEmpty()) return null;
        try {
            return MAPPER.writeValueAsString(StoredSeatAvailability.from(seatAvailability.get()));
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize seat availability", e);
        }
    }

    private Optional<SeatAvailability> readSeatAvailability(String json) {
        if (json == null) {
            return Optional.empty();
        }
        try {
            StoredSeatAvailability stored = MAPPER.readValue(json, StoredSeatAvailability.class);
            return Optional.of(stored.toDomain());
        } catch (Exception e) {
            throw new RuntimeException("Failed to deserialize seat availability", e);
        }
    }

    private record StoredJourney(List<StoredLeg> legs,
                                 StoredDeparture departure,
                                 StoredStop fromStop,
                                 StoredStop toStop,
                                 int totalDurationMinutes,
                                 float totalPriceInNok) {
        static StoredJourney from(Journey journey) {
            return new StoredJourney(
                    journey.getLegs().stream().map(StoredLeg::from).toList(),
                    journey.getDeparture() == null ? null : StoredDeparture.from(journey.getDeparture()),
                    StoredStop.from(journey.getFromStop()),
                    StoredStop.from(journey.getToStop()),
                    journey.getTotalDurationMinutes(),
                    journey.getTotalPriceInNok()
            );
        }

        Journey toDomain() {
            List<Leg> domainLegs = legs.stream().map(StoredLeg::toDomain).toList();
            Departure domainDeparture = departure == null ? null : departure.toDomain();
            return new Journey(
                    domainLegs,
                    domainDeparture,
                    fromStop.toDomain(),
                    toStop.toDomain(),
                    totalDurationMinutes,
                    totalPriceInNok
            );
        }
    }

    private record StoredLeg(Mode mode, String fromStop, String toStop, int durationMinutes) {
        static StoredLeg from(Leg leg) {
            return new StoredLeg(leg.getMode(), leg.getFromStop(), leg.getToStop(), leg.getDurationMinutes());
        }

        Leg toDomain() {
            return new Leg(mode, fromStop, toStop, durationMinutes);
        }
    }

    private record StoredDeparture(Mode mode,
                                   String tripId,
                                   String line,
                                   String destination,
                                   LocalDateTime plannedTime,
                                   int delayMinutes) {
        static StoredDeparture from(Departure departure) {
            return new StoredDeparture(
                    departure.getMode(),
                    departure.getTripId(),
                    departure.getLine(),
                    departure.getDestination(),
                    departure.getPlannedTime(),
                    departure.getDelayMinutes()
            );
        }

        Departure toDomain() {
            return new Departure(mode, tripId, line, destination, plannedTime, delayMinutes);
        }
    }

    private record StoredStop(String id, String name, String location) {
        static StoredStop from(Stop stop) {
            return new StoredStop(stop.getId(), stop.getName(), stop.getLocation());
        }

        Stop toDomain() {
            return new Stop(id, name, location);
        }
    }

    private record StoredSeatAvailability(String tripId, int capacity, int occupied) {
        static StoredSeatAvailability from(SeatAvailability availability) {
            return new StoredSeatAvailability(
                    availability.getTripId(),
                    availability.getCapacity(),
                    availability.getOccupied()
            );
        }

        SeatAvailability toDomain() {
            return new SeatAvailability(tripId, capacity, occupied);
        }
    }
}
