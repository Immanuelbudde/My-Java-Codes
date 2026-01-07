package com.version5;

import java.util.Scanner;

public class ArrayExample {

	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		int arr[] = new int[5];
		for (int i = 0; i < arr.length; i++) {
			System.out.println("Please enter value:"+i);
			arr[i] = obj.nextInt();
		}
		
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
		
		System.out.println();
		
		for (int i = arr.length-1; i >=0; i--) {
			System.out.print(arr[i]+" ");
		}
	}
}
