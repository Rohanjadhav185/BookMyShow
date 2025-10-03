package com.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.mysql.cj.xdevapi.Result;

public class BookingDesk implements BookingMyShow {
	static Scanner sc = new Scanner(System.in);
int id=0;
int snackid=0;
	@Override
	public void bookTicket() throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "Rohanjadhav123");
System.out.println("----------------------------------------------------------------------------------");
System.out.println("..................................................................................");
System.out.println("=====================================TODYA'S MOVIE================================\n");

        String insertData = "select * from userMovie";
		PreparedStatement sp = con.prepareStatement(insertData);
		ResultSet s = sp.executeQuery();
		while (s.next()) {
			System.out.println("Id: "+s.getInt(1)+" "+"Movie Name: "+s.getString(2)+" "+"price: "+s.getFloat(3)+" "+"Rating: "+s.getFloat(4)+" "+"Discription: "+s.getString(5));
			
			System.out.println("===================================================================================================================");

		}
		sp.close();

		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Movie ID:");
		int movieId = scanner.nextInt();
         id=movieId;
		String query = "select * from userMovie where id = ?";
		PreparedStatement stmt = con.prepareStatement(query);
		stmt.setInt(1, movieId);
		ResultSet rs = stmt.executeQuery();

		if (rs.next()) {
           
			System.out.println("ID found. Proceed to seat booking.");
			
		} else {
            System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^");
			System.out.println("ID not found. Please try again.");
            System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^");
		}

		System.out.println("Enter Seat how many ticket you want to book:");
		int seatNumber = scanner.nextInt();
		String insertQuery = "insert into detial (movieId,movieseat ) values(?,?)";
		PreparedStatement insertStmt = con.prepareStatement(insertQuery);

		insertStmt.setInt(1, movieId);
		insertStmt.setInt(2, seatNumber);
	//	insertStmt.setString(2, rs.getString("name"));
//		insertStmt.setInt(3, seatNumber);
//		insertStmt.setDouble(4, rs.getDouble("price"));
//		insertStmt.setFloat(5, rs.getFloat("rating"));
//		insertStmt.setString(6, rs.getString("gener"));

		insertStmt.executeUpdate();
		System.out.println("::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::");
		System.out.println("Movie booked successfully and details stored in the database.");
		System.out.println("::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::");
	}
	@Override
	public void addMeal() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "Rohanjadhav123");
		System.out.println("----------------------------------------------------------------------------------");
		System.out.println("..................................................................................");
		System.out.println("=====================================TODYA'S SNACK================================");

		String insertData = "select * from userSnack";
		PreparedStatement sp1 = con.prepareStatement(insertData);
		ResultSet s = sp1.executeQuery();
		while (s.next()) {
			System.out.println("Id: "+s.getInt(1)+" "+"Snack name: "+s.getString(2)+" "+"Sanck price: "+s.getFloat(3)+" "+"Snack Discription: "+s.getString(4));
			System.out.println("===================================================================================================================");
			
			
		}
		
		
		while(true) {
		System.out.println("Enter your id to add sanck: ");
		int sid=sc.nextInt();
		
//        sp1=con.prepareStatement("insert into deteil1(SnakId)values(?)");
//       sp1.setInt(1, sid);
//       sp1.execute();
		
		String sna="insert into detial(SnakId)values(?)";
		PreparedStatement ps=con.prepareStatement(sna);
		ps.setInt(1, sid);
		ps.execute();
       ps.close();
		String Query="select * from userSnack where id = ?";
		PreparedStatement st = con.prepareStatement(Query);
		st.setInt(1, sid);
		
		ResultSet rs1 = st.executeQuery();
		
		
		while(sid==0) {
			System.out.println("Enter your valid id");
			break;
		}
		while (rs1.next()) {
             System.out.println("Id; "+" "+rs1.getInt(1)+" "+"name: "+rs1.getString(2)+" "+"Price: "+rs1.getFloat(3)+" "+"discriptions: "+rs1.getString(4)+"\n");
             System.out.println("::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::"); 

		}
		    
			
			    System.out.println("::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::"); 
				System.out.println("====================================Snack booked=========================");
				System.out.println("::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::\n");
			
				System.out.println("If you want to add another Sank to press Y otherwise press N");
			char c=sc.next().charAt(0);
			if(c=='Y') {
//				String insertSanck="insert into deteil1(SnakId)values(?)";
//				PreparedStatement ps=con.prepareStatement(insertSanck);
//				 
//				ps.setInt(1, c);
//				ps.execute();
//				
//				ps.close();
				continue;
			}else {
				
				break;
			}
			
	}
        
		
	}
		    public static void printDetails() throws Exception {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "Rohanjadhav123");
	        System.out.println("----------------------------------------Ticket Bill-------------------------------------------");
	        int total=0;
	        PreparedStatement ps=con.prepareStatement("select * from detial");
	        ResultSet rs=ps.executeQuery();
	        
	        while(rs.next()) {
	        	PreparedStatement ps1=con.prepareStatement("select * from usermovie");
	        	ResultSet rs1=ps1.executeQuery();
	        	while(rs1.next()) {
	        		if(rs.getInt(1)==rs1.getInt(1)){
	        			System.out.println(rs1.getString(2)+"\t"+rs1.getInt(3));
	        			
	        		}
	        	}
//	        	PreparedStatement ps2=con.prepareStatement("select * from usersnack");
//	        	ResultSet rs3=ps2.executeQuery();
//	        	while(rs3.next()) {
//	        		if(rs.getInt(1)==rs3.getInt(1)) {
//	        			total+=rs3.getFloat(3);
//	        			System.out.println(rs3.getString(2)+" "+ rs3.getFloat(3));
//	        		}
//	        	}
	        }
	        		
		    }
	
	public void logout() {
		System.out.println("----------------------------------");
		System.out.println("Thank you.......");
		System.out.println("------------------------------------");
	}
	
}
	      
      
      
      
      
      
      
      
      
      
      
      
   



