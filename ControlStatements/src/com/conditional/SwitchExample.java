package com.conditional;

import java.util.Scanner;

public class SwitchExample {

	public static void main(String[] args) {
		System.out.println("*****************************");
		System.out.println("****Welcome to Codegnan******");
		System.out.println("*******Offered Courses*******");
		System.out.println("*****************************");
		System.out.println("*****1.Java Full Stack********");
		System.out.println("*********2.Python Full Stack************");
		System.out.println("*********3.Data Science************");
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Please enter your choice");
		int choice = scanner.nextInt();
		
		switch(choice) {
				case 1:
					System.out.println("Duration : 120 Days");
					System.out.println("fee : 50000");
					break;
				case 2:
					System.out.println("Duration : 100 Days");
					System.out.println("fee : 45000");
					break;
				case 3:
					System.out.println("Duration : 90 Days");
					System.out.println("fee : 70000");
					break;
				default:
					System.out.println("Please enter valid choice");		
		}
	   }

}
