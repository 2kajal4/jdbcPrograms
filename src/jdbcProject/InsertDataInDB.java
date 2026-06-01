package jdbcProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertDataInDB {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			//create connection
			 Connection con =DriverManager.getConnection(
					 "jdbc:mysql://localhost:3306/kajaldb",
					 "root",
					 "root123");
			 
			 //create statement
			 Statement smt= con.createStatement();
			 
			 //execute statement
			 smt.executeUpdate("Insert into users(name,balance) values('Anwar',70000.78)");
			 
			 System.out.println("Data inserted successfullly!");
		}catch(Exception e) {
			System.out.println("Error!");
		}
	}

}
