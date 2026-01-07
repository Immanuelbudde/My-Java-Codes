package com.version2;

public class ArrayExample {

	public static void main(String[] args) {
		int arr[] = new int[5];
		for(int i = 0; i <= arr.length-1; i++) {
			System.out.println(arr[i]);
		}
		
		arr[0] = 10;
		arr[1] = 20;
		arr[2] = 40;
		arr[3] = 50;
		arr[4] = 60;
		
		for(int i = 0; i <= arr.length-1; i++) {
			System.out.println(arr[i]);
		}
	}

}
