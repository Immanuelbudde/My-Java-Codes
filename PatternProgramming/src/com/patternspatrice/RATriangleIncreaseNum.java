package com.patternspatrice;

import java.util.Scanner;

public class RATriangleIncreaseNum {
	public static void printPattern(int lines) {
		for (int i = 1; i <= lines; i++) {
			for (int star =1; star <= i; star++) {
				System.out.print(star+" ");
			}
			if(i != lines) {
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
