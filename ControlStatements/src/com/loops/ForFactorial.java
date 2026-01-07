package com.loops;

import java.util.Scanner;

public class ForFactorial {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a value:");
		int number = scanner.nextInt();
		
		if(number >= 0) {
			int fact = 1;
			for (int i = 1; i <= number; i++) {
				fact = fact * i;
			}
			System.out.println("Factorial is "+fact);
		}else {
			System.out.println("Please enter valid number");
		}
	}

}
