package oracle;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class StudentTable {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:XE";
        String user = "system";
        String pass = "mrunal@123";

        String create = "BEGIN " +
                "  EXECUTE IMMEDIATE 'CREATE TABLE students (id NUMBER PRIMARY KEY, name VARCHAR2(100), age NUMBER)'; " +
                "EXCEPTION " +
                "  WHEN OTHERS THEN " +
                "    IF SQLCODE = -955 THEN NULL; END IF; " + // -955: ORA-00955 name is already used
                "END;";
        String insert1 = "MERGE INTO students s USING (SELECT 1 id, 'Aarav' name, 20 age FROM dual) src " +
                "ON (s.id = src.id) WHEN NOT MATCHED THEN INSERT (id, name, age) VALUES (src.id, src.name, src.age)";
        String insert2 = "MERGE INTO students s USING (SELECT 2 id, 'Isha' name, 22 age FROM dual) src " +
                "ON (s.id = src.id) WHEN NOT MATCHED THEN INSERT (id, name, age) VALUES (src.id, src.name, src.age)";
        String insert3 = "MERGE INTO students s USING (SELECT 3 id, 'Rohan' name, 19 age FROM dual) src " +
                "ON (s.id = src.id) WHEN NOT MATCHED THEN INSERT (id, name, age) VALUES (src.id, src.name, src.age)";

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            try (Connection con = DriverManager.getConnection(url, user, pass);
                 Statement st = con.createStatement()) {
                st.executeUpdate(create);
                st.executeUpdate(insert1);
                st.executeUpdate(insert2);
                st.executeUpdate(insert3);
                System.out.println("Table Created!!!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
