package jdbcProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdateDataInDB2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			
			Connection con=DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/kajaldb",
					"root",
					"root123");
			String query="update users set balance = balance + ? where name = ? ";
			
			PreparedStatement ps =con.prepareStatement(query);
			
			ps.setDouble(1,3000.45);
			ps.setString(2, "Kajal");
			
			ps.executeUpdate();
			
			System.out.println("Balance updated successfully");
		}catch(Exception e) {
			System.out.println("Error!");
			e.printStackTrace();
		}

	}

}
