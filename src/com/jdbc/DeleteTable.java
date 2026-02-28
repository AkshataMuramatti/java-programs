package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DeleteTable {
	static final String URL = "jdbc:mysql://localhost/danamma";
	   static final String USER = "root";
	   static final String PASS = "12345";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 try(Connection conn = DriverManager.getConnection(URL, USER, PASS);
		         Statement stmt = conn.createStatement();) {		      
		         String sql = "DELETE FROM  Employees" +"WHERE empid = 4";
		         stmt.executeUpdate(sql);
		         ResultSet rs = stmt.executeQuery(sql);
		         System.out.println("deleted succussfully");
		        while(rs.next()){
		            //Display values
		            System.out.print("empID: " + rs.getString("empid"));
		            System.out.print(", NAME: " + rs.getString("enpname"));
		            System.out.print(", CITY: " + rs.getString("city"));
		            System.out.println(", SALARY: " + rs.getString("salary"));
		         }
		         rs.close();
		      } catch (SQLException e) {
		         e.printStackTrace();
		      } 
		

		   
		   //static final String QUERY = "SELECT empid,empname ,city,salary FROM Employees12";

	}

}
