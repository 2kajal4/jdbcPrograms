package jdbcProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DeleteDataFromDB2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {

		Connection con=DriverManager.getConnection(
				"jdbc:mysql://localhost:3306/kajaldb",
				"root",
				"root123");
		
		String query="Delete from users where name = ?";
		
		PreparedStatement ps =con.prepareStatement(query);
		
		ps.setString(1, "Anam");
		
		ps.executeUpdate();
		
		System.out.println("users deleted successfully!");
		
	}catch(Exception e) {
		System.out.println("Error!");
		e.printStackTrace();
	}

}
}