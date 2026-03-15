import java.sql.*;

public class BusService {

    public static void viewBuses() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM buses";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\nAvailable Buses:\n");

            while(rs.next()) {

                int id = rs.getInt("bus_id");
                String name = rs.getString("bus_name");
                String source = rs.getString("source");
                String destination = rs.getString("destination");

                System.out.println(id + " | " + name + " | " + source + " -> " + destination);
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}