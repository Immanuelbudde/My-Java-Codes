package com.loops;

import java.util.Scanner;

public class ForFactorial2 {
	public static int getFact(int number) {
		int fact = 1;
		for (int i = 1; i <= number; i++) {
			fact = fact * i;
		}
		return fact;
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a value:");
		int number = scanner.nextInt();
		int result = getFact(number);
		
		
		System.out.println("Factorial is "+result);

	}

}
