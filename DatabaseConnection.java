import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/inventory_db";

    private static final String USER = "root";

    public static Connection getConnection()
            throws SQLException {
        return DriverManager.getConnection(
            URL, USER, System.getenv("DB_PASSWORD"));
    }

    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            System.out.println("Database connected successfully!");
        } catch (SQLException e) {
            System.out.println("Connection failed!");
            System.out.println(e.getMessage());
        }
    }
}