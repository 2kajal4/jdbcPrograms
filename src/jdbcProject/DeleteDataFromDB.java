package jdbcProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DeleteDataFromDB {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			Connection con =DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/kajaldb",
					"root",
					"root123");
			
			Statement smt=con.createStatement();
			smt.executeUpdate("Delete from users where id=3");
			
			System.out.println("Data deleted successfully");
			
		}catch(Exception e) {
			System.out.println("Error!");
			e.printStackTrace();
		}

	}

}
