import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== BUS RESERVATION SYSTEM =====");
            System.out.println("1 Register");
            System.out.println("2 Login");
            System.out.println("3 Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    UserService.registerUser();
                    break;

                case 2:

                    String name = UserService.loginUser();

                    if (name != null) {

                        System.out.println("Welcome " + name);

                        while (true) {

                            System.out.println("\n===== USER MENU =====");
                            System.out.println("1 View Buses");
                            System.out.println("2 Book Ticket");
                            System.out.println("3 My Bookings");
                            System.out.println("4 Cancel Ticket");
                            System.out.println("5 Logout");

                            int option = sc.nextInt();

                            if (option == 1) {

                                BusService.viewBuses();

                            } 
                            else if (option == 2) {

                                BookingService.bookTicket(name);

                            } 
                            else if (option == 3) {

                                BookingService.viewBookings(name);

                            } 
                            else if (option == 4) {

                                BookingService.cancelBooking();

                            } 
                            else if (option == 5) {

                                System.out.println("Logging out...");
                                break;

                            } 
                            else {

                                System.out.println("Invalid option");

                            }

                        }

                    }

                    break;

                case 3:

                    System.out.println("Thank you for using the system.");
                    System.exit(0);

                default:

                    System.out.println("Invalid choice");

            }

        }

    }

}