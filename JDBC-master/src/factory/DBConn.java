package factory;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConn {
    public static Connection getConn() throws Exception {
        // Adjust database, user, and password
        String url = "jdbc:mysql://localhost:3306/jdbc";
        String user = "root";
        String password = "$upriy@john07";

        // Load MySQL driver (optional in modern JDBC, but safe to include)
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Return connection
        return DriverManager.getConnection(url, user, password);
    }
}
