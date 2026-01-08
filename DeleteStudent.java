package oracle;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteStudent {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:XE"; // Oracle XE default
        String user = "system";       // or your app user
        String pass = "mrunal@123";     // replace with your actual password

        String sql = "DELETE FROM students WHERE id = ?";

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter student ID to delete: ");
            int id = sc.nextInt();

            Class.forName("oracle.jdbc.driver.OracleDriver");

            try (Connection con = DriverManager.getConnection(url, user, pass);
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, id);

                int count = ps.executeUpdate();

                if (count == 1) {
                    System.out.println("Student with ID " + id + " deleted successfully.");
                } else {
                    System.out.println("No student found with ID: " + id);
                }
            }
        } catch (Exception e) {
            System.out.println("Deletion failed.");
            e.printStackTrace();
        }
    }
}
