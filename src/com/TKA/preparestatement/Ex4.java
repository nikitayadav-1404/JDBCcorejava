package com.TKA.preparestatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Ex4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your id ");
		int id=sc.nextInt();
		
		System.out.println(id);
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("driver loaded:");
			 Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/college", "root", "root");
			 System.out.println("connection success");
			PreparedStatement pstm= con.prepareStatement("select * from user where id=?");
			pstm.setInt(1, id);
			ResultSet rs= pstm.executeQuery();
			while(rs.next())
			{
				System.out.print(rs.getInt("id")+"|");
				System.out.print(rs.getString("name")+"|");
				System.out.print(rs.getString("city")+"|");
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
