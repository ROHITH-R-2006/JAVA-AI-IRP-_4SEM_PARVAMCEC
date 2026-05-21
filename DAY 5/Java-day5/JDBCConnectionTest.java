import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class JDBCConnectionTest {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testing_db";
        String user = "root";
        String password = "Rohith.r2006";
    
        System.out.println("Attempting to connect to MySQL....");
   
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            if (conn != null){
                System.out.println("Connection Successful!");
                System.out.println("Database: " + conn.getCatalog());//database name will be retrieved using getCatalog() method
                System.out.println("Driver: " + conn.getMetaData().getDriverName());//driver name will be retrieved using getMetaData() method
            }
        } catch(SQLException e){
            System.out.println("Connection Failed!");
            System.out.println("Error: " + e.getMessage());
        }
    }
}


