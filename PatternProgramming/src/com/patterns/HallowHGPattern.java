package com.patterns;

import java.util.Scanner;

public class HallowHGPattern {
	public static void printPattern(int lines) {
		
		for (int i = lines; i >= 1; i--) {
			for(int space = 1; space <= lines -i; space++) {
				System.out.print(" ");
			}
			if(i != lines) {
				for (int star =1; star <= i; star++) {
					if(star == 1 || star == i) {
						System.out.print("* ");
					}else {
						System.out.print("  ");
					}
				}
				if(i != 1) {
					System.out.println();
				}
			}
			else{
				for(int star = 1; star <=i; star++) {
					System.out.print("* ");
				}
				if(i != 1) {
					System.out.println();
				}
			}
		}
		System.out.println();
		for (int i = 2; i <= lines; i++) {
			for(int space = 1; space <= lines -i; space++) {
				System.out.print(" ");
			}
			if(i != lines) {
				for(int star = 1; star <= i; star++) {
					if(star ==1 || star ==i) {
						System.out.print("* ");
					}else {
						System.out.print("  ");
					}
				}
				if(i !=1) {
					System.out.println();
				}
			}
			else {
				for(int star = 1; star <= i; star++) {
					System.out.print("* ");
				}
				if(i !=1) {
					System.out.println();
				}
			}
		}
	}

	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		System.out.println("Enter no of lines in the pattern");
		int lines = obj.nextInt();
		printPattern(lines);

	}

}
