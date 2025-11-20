package infrastructure.db;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;

public class H2ConnectionFactory {

    // blir borte når appen stopper. 
    private static final String URL = "jdbc:h2:mem:kollektivdb;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    
}
