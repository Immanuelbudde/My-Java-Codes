package com.conditional;

import java.util.Scanner;

public class ElseIfLadderExample {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter your percentage:");
		double percentage = scanner.nextDouble();
		
		if(percentage >= 0.0 && percentage<= 100) {
			if(percentage >= 90.00) {
				System.out.println("O grade");
			}else if(percentage >= 75.00) {
				System.out.println("A grade");
			}else if(percentage >= 60.00) {
				System.out.println("B grade");
			}else if(percentage >= 40.00) {
				System.out.println("C grade");
			}else {
				System.out.println("Failed...");
			}
		}else {
			System.out.println("Please Enter valid percentage");
		}

	}

}
