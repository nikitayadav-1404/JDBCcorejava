package com.TKA.statement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Ex1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("driver loaded");                     //url                      //uname  //pass
			 Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/college", "root", "root");
			 System.out.println("connection success:");
			 //insert query...table
			 Statement stm =con.createStatement();
			int i =stm.executeUpdate("insert into student (id,name,age)values(101,'abc',25)");
			if(i!=0)//1!=0 T 0!=0 F
			{
				System.out.println("record inserted:");
			}
			else
			{
				System.out.println("error");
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
