import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DatabaseManager
 * Handles the JDBC connection to the database.
 * TODO: Change URL, USER, and PASSWORD to match your configuration.
 */
public class DatabaseManager {

    // === MySQL (default) ===
    private static final String URL      = "jdbc:mysql://localhost:3306/game_project";
    private static final String USER     = "root";
    private static final String PASSWORD = "";

    // === PostgreSQL ===
    // private static final String URL  = "jdbc:postgresql://localhost:5432/game_project";
    // private static final String USER = "postgres";
    // private static final String PASSWORD = "";

    // === SQL Server ===
    // private static final String URL  = "jdbc:sqlserver://localhost:1433;databaseName=game_project;encrypt=true;trustServerCertificate=true;";
    // private static final String USER = "sa";
    // private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
