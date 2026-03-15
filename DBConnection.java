import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        try {

            String url = "jdbc:mysql://localhost:3306/bus";
            String user = "root";
            String password = "Nagaraju@1708";

            Connection con = DriverManager.getConnection(url, user, password);

            return con;

        } catch (Exception e) {
            System.out.println(e);
        }

        return null;
    }
}