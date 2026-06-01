package jdbcProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class UpdateDataInDB {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			
			Connection con=DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/kajaldb",
					"root",
					"root123");
			
			Statement smt=con.createStatement();
			smt.executeUpdate("update users set balance= balance+1000 where id=1");
			
			System.out.println("data updated successfully");
			
		}catch(Exception e) {
			System.out.println("Error!");
			e.printStackTrace();
		}

	}

}
