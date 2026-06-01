package jdbcProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FetchDataFromDB2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Connection con=DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/kajaldb",
					"root",
					"root123");
			
			String query="select * from users";
			
			PreparedStatement ps =con.prepareStatement(query);
			
			ResultSet rs=ps.executeQuery();
			
			 while(rs.next()) {
	                System.out.println(
	                    rs.getInt("id") + " " +
	                    rs.getString("name") + " " +
	                    rs.getDouble("balance")
	                );
	            }
			
		}catch(Exception e) {
			System.out.println("Error!");
			e.printStackTrace();
		}

	}

}
