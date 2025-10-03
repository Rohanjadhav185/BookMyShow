package com.model;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class User {
//	String UserName;
//	String pass;
	
	Scanner sc = new Scanner(System.in);
	String username;
	String password;
	
	public void user() throws Exception {
		
		
			Class.forName("com.mysql.cj.jdbc.Driver");
		
		System.out.println("Enter your name:-");
		String name=sc.next();
		
		System.out.println("Enter your mobaile number:- ");
		String mo=sc.next();
		
		System.out.println("Enter your email:- ");
		String email=sc.next();
		
		username=name+"@myshow";
		System.out.println("Generated UserName:- "+username);
		
		Random rn=new Random();
		String character="ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()<>?|";
		char []password=new char[10];
		for(int i=0; i<password.length; i++) {
			int index=rn.nextInt(character.length());
			password[i]=character.charAt(index);
		}
		String str=new String(password);
		System.out.println("===================================================================");
		System.out.println("Generated password:- "+str);
	
		
		
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/user_authontication","root","Rohanjadhav123");
			String insertdata="insert into ragistraion values(?,?)";
			PreparedStatement ps=con.prepareStatement(insertdata);
			
			ps.setString(1, username);
			ps.setString(2,new String (str));
			
			ps.execute();
			ps.close();
			con.close();
			System.out.println("========================================================================");
			System.out.println("Ragistraion successfully...........");
			System.out.println("*************************************************************************");
		
		
		
			
		}
		

	}
	



