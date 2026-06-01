package jdbcProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertDataInDB2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			Connection con=DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/kajaldb",
					"root",
					"root123");
			String query="Insert into users(name,balance) values(?,?)";
			
			PreparedStatement ps=con.prepareStatement(query);
			
			ps.setString(1,"Anam");
			ps.setInt(2,40000 );
			
			ps.executeUpdate();
			
			System.out.println("record inserted successfullly");
			
					
		}catch(Exception e) {
			System.out.println("Error!");
			e.printStackTrace();
		}
		
		

	}

}
