package com.multi.version1;

public class TwoDimArrayExample {

	public static void main(String[] args) {
		int arr[] [] = new int[3][3];
		
		arr[0] = new int[] {10,20,30};
		arr[1] = new int[] {30,40,50};
		arr[2] = new int[] {60,70,80};
		
//		arr[0][0] = 10;
//		arr[0][1] = 20;
//		arr[0][2] = 30;
//		
//		arr[1][0] = 30;
//		arr[1][1] = 40;
//		arr[1][2] = 50;
//		
//		arr[2][0] = 60;
//		arr[2][1] = 70;
//		arr[2][2] = 80;
		
		for(int i=0; i< arr.length; i++) {
			for(int j=0; j<arr[i].length; j++) {
				System.out.print(arr[i][j]+ " ");
			}
			if(i != arr.length-1) {
				System.out.println();
			}
		}

	}

}
