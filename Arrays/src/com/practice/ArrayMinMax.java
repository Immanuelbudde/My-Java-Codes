package com.practice;

public class ArrayMinMax {
	public static void printMinMax(int arr[]) {
		int min = arr[0];
		int max = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if(arr[i] < min) {
				min = arr[i];
			}
			if(arr[i] > max) {
				max = arr[i];
			}
		}
		System.out.println("Minimun value "+min);
		System.out.println("Maximum value "+max);
	}

	public static void main(String[] args) {
		int arr[] = {-34,17,85,10,7,-99,66,74,-111};
		printMinMax(arr);

	}

}
