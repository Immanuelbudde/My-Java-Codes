package com.practice;

public class ArraySort {
	public static void sort(int arr[]) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = i+1; j < arr.length; j++) {
				int temp = 0;
				if(arr[i] > arr[j]) {
					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;//temp = arr[i]
				}
			}
		}
		
	}

	public static void main(String[] args) {
		int input[] = {74, 51, -11, 12, -14, 3, 25, -100, -456};
		System.out.println("Before Sorting");
		for (int i = 0; i < input.length; i++) {
			System.out.print(input[i]+" ");
		}
		sort(input);
		System.out.println();
		System.out.println("After Sorting");
		for (int i = 0; i < input.length; i++) {
			System.out.print(input[i]+" ");
		}

	}

}
