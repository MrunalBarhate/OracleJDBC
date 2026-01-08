package oracle;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateStudentMarks {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:XE"; // Oracle XE default
        String user = "system";       // or your app user
        String pass = "mrunal@123";     // replace with your actual password

        String sql = "UPDATE students SET marks = ? WHERE id = ?";

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter student ID to update: ");
            int id = sc.nextInt();

            System.out.print("Enter new marks: ");
            int marks = sc.nextInt();

            Class.forName("oracle.jdbc.driver.OracleDriver");

            try (Connection con = DriverManager.getConnection(url, user, pass);
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, marks);
                ps.setInt(2, id);

                int count = ps.executeUpdate();

                if (count == 1) {
                    System.out.println("Marks updated successfully for student ID: " + id);
                } else {
                    System.out.println("No student found with ID: " + id);
                }
            }
        } catch (Exception e) {
            System.out.println("Update failed.");
            e.printStackTrace();
        }
    }
}
