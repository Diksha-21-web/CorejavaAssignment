import java.sql.*;

public class DBConnection {
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library_db",
                "root",
                "Root@123"   // change if needed
            );

            System.out.println("Connected");
            return con;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}