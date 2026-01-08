package oracle;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class FetchStudents {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:XE"; // Oracle XE default
        String user = "system";       // use  username
        String pass = "mrunal@123";

        // Query to fetch all rows
        String sql = "SELECT id, name, age FROM students ORDER BY id";

        try {
            // Load driver
            Class.forName("oracle.jdbc.driver.OracleDriver");

            // Open connection
            try (Connection con = DriverManager.getConnection(url, user, pass);
                 Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                // Print header
                System.out.println("-------------------------------------------------");
                System.out.printf("%-5s %-20s %-5s%n", "ID", "NAME", "AGE");
                System.out.println("-------------------------------------------------");

                // Iterate through ResultSet
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    int age = rs.getInt("age");
                    System.out.printf("%-5d %-20s %-5d%n", id, name, age);
                }

                System.out.println("-------------------------------------------------");
                System.out.println("Fetch complete.");
            }
        } catch (Exception e) {
            System.out.println("Fetch failed.");
            e.printStackTrace();
        }
    }
}
