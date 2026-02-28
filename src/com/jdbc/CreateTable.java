package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateTable {

	public static void main(String[] args) {
		                                                       
		// TODO Auto-generated method stub
		try {
		      Class.forName("com.mysql.jdbc.Driver").newInstance();

		      // serverhost = localhost, port=3306, username=root, password=12345
		      Connection cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Akshata", "root", "12345");
		      Statement smt = cn.createStatement();

		      // query to create table Employees with 
		      // fields name(empid,empname,dob,city,salary)
		      String q = "create table Employees12(empid varchar(10) primary key,empname varchar(45),city varchar(45),salary varchar(45))";

		      // to execute the update
		      smt.executeUpdate(q);
		      System.out.println("Table Created....");

		      cn.close();

		    } catch (Exception e) {
		      System.out.println(e.getMessage());
		    }

	}

}
