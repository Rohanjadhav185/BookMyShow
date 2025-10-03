package com.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;



public class Login extends User {
	String user;
	String pass;
	Scanner sc=new Scanner(System.in);
	
	public void log() throws Exception{
		Scanner sc=new Scanner(System.in);
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/user_authontication","root","Rohanjadhav123");
		
		String ritrvedata="select * from ragistraion";
		
		PreparedStatement ps=con.prepareStatement(ritrvedata);
		
		ResultSet rs=ps.executeQuery();
		
		System.out.println("Enter your UserName:- ");
		user=sc.next();
		
		System.out.println("Enter your Password:- ");
        pass=sc.next();
		
		boolean flag=false;
		
		while(rs.next()) {
			if(user.equals(rs.getString(1))) {
			
		
			
				if(pass.equals(rs.getString(2))) {
			
				System.out.println("Login successfully...............");
				System.out.println("============================================================");
				
		}else {
			System.out.println("incorrect password");
			
			System.exit(0);
		}
			flag=true;
			
			
			
		}
		}
		if(!flag) {
			System.out.println("incorrect username");
			System.exit(0);
		}
		rs.close();
		ps.execute();
		ps.close();
		con.close();
		
}
}






