package com.practice;

import java.util.Scanner;

public class PalindrameNumber {
	public static boolean checkPalindrome(int number) {
		int original_number = number;
		int revNumber = 0;
		while(number > 0) {
			int digit = number % 10;
			revNumber = revNumber *10 + digit;
			number = number/10;
		}
		return original_number == revNumber;
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a number:");
		boolean result = checkPalindrome(scanner.nextInt());
		if(result) {
			System.out.println("Palindrome");
		}else {
			System.out.println("Not Palindrome");
		}
		

	}

}
