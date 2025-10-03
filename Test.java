package com.user;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import com.config.BookingDesk;
import com.model.Admin;
import com.model.Login;
import com.model.User;


;

public class Test {

	public static void main(String[] args) throws Exception {
		BookingDesk desk = new BookingDesk();
		Scanner scanner = new Scanner(System.in);

//		User u=new User();
//		u.user();
//		Login l=new Login();
//		l.log();
		while (true) {
			System.out.println("Enter your choice \n1.Add Movie And sanck\n2.Show The Menu Bar");
			int ch1 = scanner.nextInt();
			switch (ch1) {
			case 1:
				Admin a = new Admin();
				a.add();

				break;
			case 2:
				while (true) {
					
				
					System.out.println("\nChoose an option from the below list:");
					System.out.println("1. Book Movie Ticket");
					System.out.println("2. Add Snack");
					System.out.println("3. Print Booking Details");
					System.out.println("4. Log Out");
					System.out.print("Enter your choice: ");
					int choice = scanner.nextInt();

					switch (choice) {
					case 1:

					

						desk.bookTicket();

						break;

					case 2:

						desk.addMeal();

						break;
					case 3:
						 desk.printDetails();
						break;

					case 4:
						 desk.logout();
						System.exit(0);
						break;
					}

				}

			default:
				break;
			}
		}


	}
}
