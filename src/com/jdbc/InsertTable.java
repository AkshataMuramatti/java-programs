package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;


public class InsertTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
		      Class.forName("com.mysql.jdbc.Driver").newInstance();

		      // serverhost = localhost, port=3306, username=root, password=12345
		      Connection cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/danamma", "root", "12345");
		      //String q = "INSERT INTO employees (empid,empname,city,salary) values(101,'Danamma','bengalore','40000'),(102',Akshata','mysore','50000'),(103,'Ashwini','bagalkot','80000'),(104',reka','bilagi','15000'),(105',kiiii','mudhol','35000')";

		      Statement stmt = cn.createStatement(); 
			  
	            // executeUpdate() is used for INSERT, UPDATE, 
	            // DELETE statements.It returns number of rows 
	            // affected by the execution of the statement 
	            int result = stmt.executeUpdate( 
	                "insert into Employees(empid,empname,city,salary) values('5','akshata','bengalore','50000'),('3','reka','bilagi','35000'),('2','ashwini','bagalkote','80000')"); 
	  
	            // if result is greater than 0, it means values 
	            // has been added 
	            if (result > 0) 
	                System.out.println("successfully inserted"); 
	  
	            else
	                System.out.println( 
	                    "unsucessful insertion "); 
	  
	            // closing connection 
	            cn.close();

		    } catch (Exception e) {
		      System.out.println(e.getMessage());
		    }

	}

}
