import java.sql.*;
import java.util.Scanner;

public class BookingService {

    static Scanner sc = new Scanner(System.in);

   public static void bookTicket(String user) {

    try {

        Connection con = DBConnection.getConnection();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Bus ID: ");
        int busId = sc.nextInt();

        int seat;

        while(true){

            System.out.print("Enter Seat Number (1-20): ");
            seat = sc.nextInt();

            if(seat >= 1 && seat <= 20){
                break;
            }
            else{
                System.out.println("Invalid seat! Choose between 1-20.");
            }
        }

        // CHECK IF SEAT ALREADY BOOKED
        String checkQuery = "SELECT * FROM bookings WHERE bus_id=? AND seat_no=?";
        PreparedStatement checkPs = con.prepareStatement(checkQuery);

        checkPs.setInt(1, busId);
        checkPs.setInt(2, seat);

        ResultSet rs = checkPs.executeQuery();

        if(rs.next()){
            System.out.println("Seat already booked! Choose another seat.");
            return;
        }

        // INSERT BOOKING
        String query = "INSERT INTO bookings(username,bus_id,seat_no) VALUES(?,?,?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, user);
        ps.setInt(2, busId);
        ps.setInt(3, seat);

        ps.executeUpdate();

        System.out.println("Ticket booked successfully!");

    } catch(Exception e){
        System.out.println(e);
    }
}

    public static void viewBookings(String user) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM bookings WHERE username=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, user);

            ResultSet rs = ps.executeQuery();

            System.out.println("\nYour Bookings:");

            while(rs.next()) {

                System.out.println(
                        "Booking ID: " + rs.getInt("booking_id") +
                        " | Bus ID: " + rs.getInt("bus_id") +
                        " | Seat: " + rs.getInt("seat_no")
                );
            }

        } catch(Exception e){
            System.out.println(e);
        }
    }

    public static void cancelBooking() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Booking ID to cancel: ");
            int id = sc.nextInt();

            String query = "DELETE FROM bookings WHERE booking_id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Booking cancelled successfully!");
            else
                System.out.println("Booking not found.");

        } catch(Exception e){
            System.out.println(e);
        }
    }
}