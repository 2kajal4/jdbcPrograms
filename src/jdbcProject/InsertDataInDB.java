package jdbcProject;

import java.sql.*;

public class InsertDataInDB {

    public static void main(String[] args) {

        try {
            // 1. Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Create connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/kajaldb",
                    "root",
                    "root123"
            );

            // 3. Create statement
            Statement smt = con.createStatement();

            // 4. Execute query
            smt.executeUpdate("INSERT INTO users(name, balance) VALUES('Anwar', 70000.78)");

            System.out.println("Data inserted successfully!");

            // 5. Close connection
            smt.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
