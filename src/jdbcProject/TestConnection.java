package jdbcProject;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestConnection {
	
	 public static void main(String[] args) {

	try {
		Connection con = DriverManager.getConnection(
				"jdbc:mysql://localhost:3306/kajaldb",
				"root",
				"root123");
		
		System.out.println("Connection established succcessfully !");
	}catch(Exception e)
	{
		System.out.println("Error!");
	}
}
}