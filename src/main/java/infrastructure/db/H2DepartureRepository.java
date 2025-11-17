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
        String sql = "SELECT mode, line, destination, departure_time, platform FROM departures WHERE stop_id = ? ORDER BY departure_time ASC";
        List<Departure> result = new ArrayList<>();
        try (Connection conn = H2ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, stopId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Mode mode = Mode.valueOf(rs.getString("mode")); // fordi vi lagret BUS/TRAIN osv
                    String line = rs.getString("line");
                    String destination = rs.getString("destination");
                    LocalDateTime departureTime = rs.getTimestamp("departure_time").toLocalDateTime();
                    int platform = rs.getInt("platform");

                    result.add(new Departure(
                            mode,
                            line,
                            destination,
                            departureTime,
                            platform
                    ));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }
}

