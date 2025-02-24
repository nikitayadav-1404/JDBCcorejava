package com.TKA.statement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Ex6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("driver loaded");                     //url                      //uname  //pass
			 Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/college", "root", "root");
			 System.out.println("connection success:");
			 //update query...table
			 Statement stm =con.createStatement();
			ResultSet rs=stm.executeQuery("select * from student");
			
			while(rs.next())
			{
			
		    System.out.print(rs.getInt("id")+"|");
			System.out.print(rs.getString("name")+"|");
			System.out.print(rs.getInt("age")+"|");
			System.out.println();
			
			System.out.println();
			
			}
			con.close();			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}



	}

}
