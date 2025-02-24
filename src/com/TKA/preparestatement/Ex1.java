package com.TKA.preparestatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Ex1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your id");
		int id=sc.nextInt();
		System.out.println("enter your name:");
		String nm=sc.next();
		System.out.println("enter your city:");
		
		String city=sc.next();
		System.out.println(id+" "+nm+" "+city);
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("driver loaded:");
			 Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/college", "root", "root");
			 System.out.println("connection success");
			PreparedStatement pstm= con.prepareStatement("insert into user (id,name,city)values (?, ?, ?)");
			pstm.setInt(1, id);
			pstm.setString(2, nm);
			pstm.setString(3, city);
			int i=pstm.executeUpdate();
			if(i!=0)
			{
				System.out.println("record inserted");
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
