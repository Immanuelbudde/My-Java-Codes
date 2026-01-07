package com.conditional;

import java.util.Scanner;

public class IfelseExample {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter your name:");
		String name = scanner.next();
		System.out.println("Enter your age:");
		int age = scanner.nextInt();
		if(age >= 0 && age <= 150) {
			if(age>=18) {
				System.out.println("Hello "+name+" Your are eligible for vote");
				if(age >= 60) {
					System.out.println("You are senior citizen");
				}
			}else {
				System.out.println("Hello "+name+" Your are not eligible for vote");
			}
		}else {
			System.out.println("Please enter valid age");
		}
	}
}
