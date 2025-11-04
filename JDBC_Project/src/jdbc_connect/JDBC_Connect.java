package jdbc_connect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JDBC_Connect {
    public static void main(String[] args) {

        // ✅ Update the URL to match your database name
        String url = "jdbc:postgresql://localhost:5432/student_portal";
        String username = "postgres";  // your PostgreSQL username
        String password = "Balaji1812"; // change this to your actual password

        try {
            // 1️⃣ Load PostgreSQL driver
            Class.forName("org.postgresql.Driver");
            System.out.println("✅ Driver Loaded Successfully!");

            // 2️⃣ Establish the connection
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("✅ Connection Established Successfully!");

            // 3️⃣ Create a Statement object
            Statement st = con.createStatement();

            // 4️⃣ Run SQL query
            String query = "SELECT * FROM student_details ORDER BY student_id ASC";

            // 5️⃣ Execute query and store results
            ResultSet rs = st.executeQuery(query);

            // 6️⃣ Process and display the results
            System.out.println("\n🎓 Student Details:\n");
            while (rs.next()) {
                int id = rs.getInt("student_id");
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                int age = rs.getInt("age");
                java.sql.Date dob = rs.getDate("dob");
                String department = rs.getString("department");
                String email = rs.getString("email");

                System.out.println(id + ": " + firstName + " " + lastName + " | Age: " + age +
                                   " | DOB: " + dob + " | Dept: " + department +
                                   " | Email: " + email);
            }

            // 7️⃣ Close all resources
            rs.close();
            st.close();
            con.close();
            System.out.println("\n✅ Connection Closed Successfully!");

        } catch (ClassNotFoundException e) {
            System.out.println("❌ PostgreSQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ Database connection failed!");
            e.printStackTrace();
        }
    }
}
