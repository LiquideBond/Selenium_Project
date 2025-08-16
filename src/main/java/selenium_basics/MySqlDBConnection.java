package selenium_basics;

import java.sql.*;

public class MySqlDBConnection {
    public static void main(String[] args) {
        String connectionUrl = "jdbc:mysql://localhost:3306/student";

        try {
            Connection conn = DriverManager.getConnection(connectionUrl, "root", "admin");
            PreparedStatement ps = conn.prepareStatement("select * from student_details");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
               // long id = rs.getLong("ID");
                String name = rs.getString("student_name");
                String enrollmentNumber = rs.getString("student_enrollment_number");
                System.out.println(name);
                System.out.println(enrollmentNumber);

                // do something with the extracted data...
            }
        } catch (SQLException e) {
            // handle the exception
            e.printStackTrace();
        }
    }
}
