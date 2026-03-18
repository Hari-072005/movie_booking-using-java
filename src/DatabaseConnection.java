import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // Database credentials
    private static final String URL = "jdbc:mysql://localhost:3306/moviebookingapp";  // Change to your database URL
    private static final String USER = "hari";  // Replace with your MySQL username
    private static final String PASSWORD = "1983";  // Replace with your MySQL password

    // Static method to establish a database connection
    public static Connection connect() {
        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish and return the connection
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            System.out.println("MySQL JDBC Driver not found!");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Connection failed! Check your database URL, username, and password.");
        }
        return null; // Return null if connection fails
    }

    public static void main(String[] args) {
        // Test the connection from the main method
        try (Connection connection = connect()) {
            if (connection != null) {
                System.out.println("Connection successful!");
            } else {
                System.out.println("Failed to establish connection.");
            }
        } catch (SQLException e) {
            System.out.println("Error closing the connection.");
            e.printStackTrace();
        }
    }
}
