package com.loops;

import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter no of numbers in the series:");
		int number = scanner.nextInt();
		
		int first = 0;
		int second = 1;
		//System.out.print(first+ " "+second+" ");
		for(int i=3; i<=number; i++) {
			int next = first+second;
			System.out.print(next+" ");
			
			first = second;
			second = next;
		}

	}

}
