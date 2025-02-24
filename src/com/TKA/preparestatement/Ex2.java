package com.TKA.preparestatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Ex2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your id for update");
		int id=sc.nextInt();
		System.out.println("enter your new name for updating:");
		 String nm=sc.next();
		
		System.out.println(id+" "+nm);
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("driver loaded:");
			 Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/college", "root", "root");
			 System.out.println("connection success");
			PreparedStatement pstm= con.prepareStatement("update user set name=? where id=?");
			pstm.setString(1, nm);
			pstm.setInt(2, id);
			int i=pstm.executeUpdate();
			if(i!=0)
			{
				System.out.println("record update");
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
