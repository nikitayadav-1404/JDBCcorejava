package com.TKA.preparestatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Ex3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your id for delete");
		int id=sc.nextInt();
		
		
		System.out.println(id);
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("driver loaded:");
			 Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/college", "root", "root");
			 System.out.println("connection success");
			PreparedStatement pstm= con.prepareStatement("delete from user where id=?");
			pstm.setInt(1, id);
			int i=pstm.executeUpdate();
			if(i!=0)
			{
				System.out.println("record delete");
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
