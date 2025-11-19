package infrastructure.db;

/**
Enkel hjelpefunksjon for å sette opp en delt in-memory H2-tilkobling og kjøre oppstartsskript for skjema og testdata.
 */

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.stream.Collectors;

public final class H2ConnectionFactory {

    private static final String URL = "jdbc:h2:mem:transportdb;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";
    private static volatile boolean initialized = false;

    private H2ConnectionFactory() {
    }

    public static Connection getConnection() throws SQLException {
        ensureInitialized();
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static synchronized void ensureInitialized() {
        if (initialized) {
            return;
        }
        runSqlScript("schema.sql");
        runSqlScript("data.sql");
        initialized = true;
    }

    private static void runSqlScript(String resource) {
        try (InputStream in = H2ConnectionFactory.class.getClassLoader().getResourceAsStream(resource)) {
            if (in == null) {
                System.err.println("Could not find resource " + resource);
                return;
            }
            String sql = new BufferedReader(new InputStreamReader(in))
                    .lines()
                    .collect(Collectors.joining("\n"));

            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                    Statement stmt = conn.createStatement()) {
                for (String part : sql.split(";")) {
                    String trimmed = part.trim();
                    if (!trimmed.isEmpty()) {
                        stmt.execute(trimmed);
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed running SQL resource " + resource, e);
        }
    }
}
