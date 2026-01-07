package com.practice;

import java.util.Scanner;

public class PrimeNumber {
	public static boolean checkPrime(int number) {
		boolean isPrime = true;
		for(int i = 2; i <= number /2; i++) {
			if(number%i ==0) {
				isPrime = false;
				break;
			}
		}
		return isPrime;
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner (System.in);
		System.out.println("Enter a number:");
		boolean isPrime = checkPrime(scanner.nextInt());
		if(isPrime) {
			System.out.println("Given number is a Prime");
		}else {
			System.out.println("Given number is not a Prime");
		}
		

	}

}
