package infrastructure.db;

import core.domain.Stop;
import core.port.StopRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class H2StopRepository implements StopRepository {

    @Override
    public Optional<Stop> findById(String id) {
        String sql = "SELECT id, name, location FROM stops WHERE id = ?";
        try (Connection conn = H2ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(
                            new Stop(
                                    rs.getString("id"),
                                    rs.getString("name"),
                                    rs.getString("location")
                            )
                    );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    @Override
    public List<Stop> findAll() {
        String sql = "SELECT id, name, location FROM stops";
        List<Stop> result = new ArrayList<>();
        try (Connection conn = H2ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                result.add(new Stop(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getString("location")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }
}
