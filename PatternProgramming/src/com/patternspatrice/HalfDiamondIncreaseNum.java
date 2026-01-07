package com.patternspatrice;

import java.util.Scanner;

public class HalfDiamondIncreaseNum {
	public static void printPattern(int lines) {
		for (int i = 1; i <= lines-1; i++) {
			for (int star =1; star <= i; star++) {
				System.out.print(star+" ");
			}
			if(i != lines-1) {
				System.out.println();
			}
		}
		System.out.println();
		for (int i = lines; i >= 1; i--) {
			for (int star =1; star <= i; star++) {
				System.out.print(star+" ");
			}
			if(i != 1) {
				System.out.println();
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
