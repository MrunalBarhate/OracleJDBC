package oracle;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class InsertStudent {
    public static void main(String[] args) {
        // Update these for your environment
        String url = "jdbc:oracle:thin:@localhost:1521:XE"; // Oracle XE default
        String user = "system";       // or your dedicated app user
        String pass = "mrunal@123";     // your actual password

        // SQL insert with placeholders
        String sql = "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";

        // Use Scanner for console input
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter student ID (NUMBER): ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Enter student Name (VARCHAR2): ");
            String name = sc.nextLine();

            System.out.print("Enter student Age (NUMBER): ");
            int age = sc.nextInt();

            // Load Oracle driver
            Class.forName("oracle.jdbc.driver.OracleDriver");

            // Open connection and insert
            try (Connection con = DriverManager.getConnection(url, user, pass);
                 PreparedStatement ps = con.prepareStatement(sql)) {

                // Bind parameters
                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setInt(3, age);

                // Execute insert
                int count = ps.executeUpdate();

                // Confirm success
                if (count == 1) {
                    System.out.println("Insertion Successful! Student added: ID=" + id + ", Name=" + name + ", Age=" + age);
                } else {
                    System.out.println("Insertion did not affect any rows.");
                }
            }
        } catch (Exception e) {
            System.out.println("Insertion failed.");
            e.printStackTrace();
        }
    }
}
