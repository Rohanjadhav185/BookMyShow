package com.model;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;



	public class Admin {
		
		static Scanner sc= new Scanner(System.in);
		

		public static void movie() throws Exception{
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","Rohanjadhav123");
			
			String insertMovie="insert into usermovie value(?,?,?,?,?)";
					
			PreparedStatement ps = con.prepareStatement(insertMovie);
			
			System.out.println("Enter Movie id: ");
			ps.setInt(1, sc.nextInt());
			
			System.out.println("Enter Movie name: ");
			ps.setString(2, sc.next());
			
			System.out.println("Enter Movie price: ");
			ps.setFloat(3, sc.nextFloat());
			
			System.out.println("Enter rating of Movie: ");
			ps.setFloat(4, sc.nextFloat());
			
			System.out.println("Enter Movie Content: ");
			ps.setString(5, sc.next()); 
			
			ps.execute();
			
			ps.close();
			con.close();
			System.out.println("Stored in DB......");		
		}
		
		public static void snack() throws Exception{
	Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","Rohanjadhav123");
			
			String insertSnack="insert into usersnack value(?,?,?,?)";
					
			PreparedStatement ps = con.prepareStatement(insertSnack);
			
			System.out.println("Enter Snack id: ");
			ps.setInt(1, sc.nextInt());
			
			System.out.println("Enter Snack name: ");
			ps.setString(2, sc.next());
			
			System.out.println("Enter Snack price:");
			ps.setFloat(3, sc.nextFloat());
					
			System.out.println("Enter Snack discription: ");
			ps.setString(4, sc.next());
			
			ps.execute();
			ps.close();
			con.close();
			
			System.out.println("Stored in DB.......");

		}
		
//		public static void main(String[] args) throws Exception {
		public void add() throws Exception {
			while(true) {
			System.out.println(" 1. Add Movie: ");
			System.out.println(" 2. Add Snack: ");
			System.out.println(" 3. Exit...... ");

			
			System.out.println("Enter your choice: ");
			int ch = sc.nextInt();
			
			switch(ch) {
			case 1:
			Admin.movie();
			break;
			case 2:
			Admin.snack();
			break;
			
			case 3:
				System.out.println("Exiting............");
				
			break;
			}
			}
		}
	}


