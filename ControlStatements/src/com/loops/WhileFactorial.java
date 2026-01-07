package com.loops;

import java.util.Scanner;

public class WhileFactorial {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a value:");
		int number = scanner.nextInt();
		
		int fact = 1;
		int i = 1;
		while ( i <= number) {
			fact = fact * i;
			i++;
		}
		System.out.println("Factorial is "+fact);

	}

}
