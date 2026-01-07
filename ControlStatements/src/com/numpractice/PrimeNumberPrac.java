package com.numpractice;

import java.util.Scanner;

public class PrimeNumberPrac {
	public static boolean checkPrime(int number){
		boolean isPrime = true;
		for(int i=2; i<= number/2; i++) {
			if(number%i==0) {
				isPrime = false;
				break;
			}
		}
		return isPrime;
	}

	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		System.out.println("Enter a number:");
		boolean isPrime = checkPrime(obj.nextInt());
		if(isPrime) {
			System.out.println("It is a Prime Number");
		}else {
			System.out.println("It is not a Prime Number");
		}
		

	}

}
