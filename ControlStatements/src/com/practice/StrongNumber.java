package com.practice;

import java.util.Scanner;

import com.loops.ForFactorial2;

public class StrongNumber {
	public static boolean checkStrong(int number) {
		int original_number = number;
		int strong_number = 0;
		while(number > 0) {
			int digit = number % 10;
			strong_number += ForFactorial2.getFact(digit);
			number /=10;
		}
		return original_number == strong_number;
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a numbe:");
		
		boolean result = checkStrong(scanner.nextInt());
		if(result) {
			System.out.println("Given number is a Strong number");
		}else {
			System.out.println("Given number is not a Strong number");
		}
		

	}

}
