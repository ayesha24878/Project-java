import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Added parameters to avoid handshake/SSL/timezone issues
    private static final String URL = "jdbc:mysql://localhost:3306/student_system?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Leave blank for default XAMPP/WAMP

    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.err.println("CRITICAL: MySQL Connector JAR is missing from your project build path!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("CRITICAL: Database connection failed. Check URL, credentials, or MySQL status.");
            e.printStackTrace();
        }
        return con;
    }
}