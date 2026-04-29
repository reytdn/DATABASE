import java.sql.*;
import java.util.Scanner;

public class JavaDatabaseDemo {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/javadb"; 
        String user = "root";
        String password = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(url, user, password);

            Scanner INPUT = new Scanner(System.in);

            String query = "SELECT studentid, lname, fname, mi FROM students";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            System.out.println("Existing Students in the database:");
            while (resultSet.next()) {
                String studentid = resultSet.getString("studentid");
                String lname = resultSet.getString("lname");
                String fname = resultSet.getString("fname");
                String mi = resultSet.getString("mi");
                System.out.println("Student ID: " + studentid + ", Last Name: " + lname + ", First Name: " + fname + ", MI: " + mi);
            }
            resultSet.close();
            statement.close();

            String insertQuery = "INSERT INTO students (studentid, lname, fname, mi) VALUES (?, ?, ?, ?)";

            System.out.println();
            System.out.println("Add a new student to the database.");
            System.out.print("Enter Student ID: ");
            String studentid = INPUT.nextLine();
            System.out.print("Enter Last Name: ");
            String lname = INPUT.nextLine();
            System.out.print("Enter First Name: ");
            String fname = INPUT.nextLine();
            System.out.print("Enter Middle Initial: ");
            String mi = INPUT.nextLine();

            
            PreparedStatement insertStmt = connection.prepareStatement(insertQuery);
            insertStmt.setString(1, studentid);
            insertStmt.setString(2, lname);
            insertStmt.setString(3, fname);
            insertStmt.setString(4, mi);
            insertStmt.executeUpdate();
            insertStmt.close();

            System.out.println("Successfully added the student: " +
                               lname + ", " + fname + " " + mi);

            connection.close();
            INPUT.close();

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Connection failed!");
            e.printStackTrace();
        }
    }
}
