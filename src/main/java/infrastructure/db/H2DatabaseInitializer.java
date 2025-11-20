package infrastructure.db;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.Statement;
import java.util.stream.Collectors;

public class H2DatabaseInitializer {

    public static void init() {
        runSqlFromResource("schema.sql");
        runSqlFromResource("data.sql");
    }

    private static void runSqlFromResource(String resourceName) {
        try (Connection conn = H2ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             InputStream in = H2DatabaseInitializer.class.getClassLoader().getResourceAsStream(resourceName);
             BufferedReader reader = (in == null) ? null : new BufferedReader(new InputStreamReader(in))
        ) {
            if (in == null || reader == null) {
                System.err.println("Fant ikke " + resourceName);
                return;
            }

            String sql = reader.lines().collect(Collectors.joining("\n"));

            for (String part : sql.split(";")) {
                String trimmed = part.trim();
                if (!trimmed.isEmpty()) {
                    stmt.execute(trimmed);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}