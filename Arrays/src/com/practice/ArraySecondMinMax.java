package com.practice;

public class ArraySecondMinMax {
	public static void printMinMax(int arr[]) {
		int min = Integer.MAX_VALUE;
		int max = Integer.MIN_VALUE;
		int smin = Integer.MAX_VALUE;
		int smax = Integer.MIN_VALUE;
		for (int i = 0; i < arr.length; i++) {
			if(arr[i] < min) {
				smin = min;
				min = arr[i];
			}else if(arr[i] > min && arr[i] < smin) {
				smin = arr[i];
			}
			if(arr[i] > max) {
				smax = max;
				max = arr[i];
			}else if(arr[i] < max && arr[i] > smax) {
				smax = arr[i];
			}
		}
		System.out.println("Minimun value "+min);
		System.out.println("Maximum value "+max);
		System.out.println("Second Minimun value "+smin);
		System.out.println("Second Maximum value "+smax);
	}

	public static void main(String[] args) {
		int arr[] = {-34,17,85,10,7,-99,66,74,-111};
		printMinMax(arr);

	}

}
