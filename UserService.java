import java.sql.*;
import java.util.Scanner;

public class UserService {

    static Scanner sc = new Scanner(System.in);

   public static void registerUser() {

    try {

        Connection con = DBConnection.getConnection();
        Scanner sc = new Scanner(System.in);

        String name;
        String username;
        String password;

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        // Username validation (10 digits)
        while(true){

            System.out.print("Enter Username (10 digit number): ");
            username = sc.next();

            if(username.matches("\\d{10}")){
                break;
            }
            else{
                System.out.println("Username must be a 10 digit number.");
            }
        }

        // Password validation
        while(true){

            System.out.print("Enter Password (min 6 characters): ");
            password = sc.next();

            if(password.length() >= 6){
                break;
            }
            else{
                System.out.println("Password must be at least 6 characters.");
            }
        }

        String query = "INSERT INTO users(name,username,password) VALUES(?,?,?)";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, name);
        ps.setString(2, username);
        ps.setString(3, password);

        ps.executeUpdate();

        System.out.println("User Registered Successfully!");

    } catch(Exception e){

        System.out.println(e);

    }
}
  public static String loginUser() {

    try {

        Connection con = DBConnection.getConnection();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Username: ");
        String username = sc.next();

        System.out.print("Enter Password: ");
        String password = sc.next();

        String query = "SELECT name FROM users WHERE username=? AND password=?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, username);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        if(rs.next()){

            String name = rs.getString("name");

            System.out.println("Login Successful!");

            return name;   // RETURN NAME NOT USERNAME
        }
        else{

            System.out.println("Invalid credentials");
        }

    } catch(Exception e){

        System.out.println(e);

    }

    return null;
}
}