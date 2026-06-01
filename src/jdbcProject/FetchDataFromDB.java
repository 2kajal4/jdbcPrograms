package jdbcProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class FetchDataFromDB {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try{
			//create connection
			Connection con =DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/kajaldb",
					"root",
					"root123");
			
			Statement smt=con.createStatement();
			ResultSet rs=smt.executeQuery("Select * from users");
			
			while(rs.next()) {
				System.out.println(
						rs.getInt("id")+" "+
				        rs.getString("name")+" "+
					    rs.getDouble("balance"));
			}
				
		}catch(Exception e) {
			System.out.println("Error!");
			e.printStackTrace();
		}
	}

}
