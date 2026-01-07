package com.cg.operators;

import java.util.Scanner;

public class TernaryExample {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter your name:");
		String name = scanner.next();
		System.out.println("Enter your age:");
		int age = scanner.nextInt();
		
		String result = (age >= 18)? "Hello "+ name + " your eligible for vote": "Hello "+ name +" your not eligible for vote";
		System.out.println(result);

	}

}
