package com.practice;

import java.util.Scanner;

public class DigitsCount {
	public static void getCount(int number) {
		int udc = 0;
		int nrdc = 0;
		int digits[] = new int[10];
		while(number > 0) {
			int digit = number%10;
			digits[digit]++;
			number /= 10;
		}
		for(int i=0; i <digits.length; i++) {
			if(digits[i] ==1) {
				nrdc++;
			}
			if(digits[i] > 0) {
				udc++;
			}
		}
		System.out.println("Non repeated digits count "+nrdc);
		System.out.println("Unique digits count "+udc);
	}

	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		System.out.println("Enter a value:");
		int number = obj.nextInt();
		getCount(number);

	}

}
