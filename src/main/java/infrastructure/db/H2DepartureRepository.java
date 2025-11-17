package infrastructure.db;

import core.domain.Departure;
import core.port.DepartureRepository;
import shared.Mode;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class H2DepartureRepository implements DepartureRepository {

    @Override
    public List<Departure> findByStopId(String stopId) {
        String sql = """
            SELECT mode, trip_id, line, destination, departure_time, delay_minutes
            FROM departures
            WHERE stop_id = ?
            ORDER BY departure_time ASC
            """;
        List<Departure> result = new ArrayList<>();

        try (Connection conn = H2ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, stopId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Mode mode = Mode.valueOf(rs.getString("mode"));
                    String tripId = rs.getString("trip_id");
                    String line = rs.getString("line");
                    String destination = rs.getString("destination");
                    LocalDateTime plannedTime = rs.getTimestamp("departure_time").toLocalDateTime();
                    int delayMinutes = rs.getInt("delay_minutes");

                    result.add(new Departure(
                            mode,
                            tripId,
                            line,
                            destination,
                            plannedTime,
                            delayMinutes
                    ));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }
}

