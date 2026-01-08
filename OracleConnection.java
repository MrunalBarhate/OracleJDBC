package oracle;

import java.sql.Connection;
import java.sql.DriverManager;

public class OracleConnection {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:XE"; // XE is the SID for Oracle XE
        String user = "system";
        String password = "mrunal@123";

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connection Successful!");
            con.close();
        } catch (Exception e) {
            System.out.println("Connection failed.");
            e.printStackTrace();
        }
    }
}
