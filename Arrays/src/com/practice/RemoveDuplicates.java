package com.practice;

public class RemoveDuplicates {
	public static void removeDuplicates(int input[]) {
		int index = 0;
		int temp[] = new int[input.length];
		for (int i = 0; i < input.length; i++) {
			boolean isExist = false;
			for (int j = 0; j < temp.length; j++) {
				if(input[i] == temp[j]) {
					isExist = true;
					break;
				}
			}
			if(isExist == false) {
				temp[index++] = input[i];
			}
		}
		int newArr[] = new int[index];
		for(int i = 0; i < index; i++) {
			newArr[i] = temp[i];
		}
		System.out.println("After removing duplicates:");
		for (int i=0; i < newArr.length; i++) {
			System.out.print(newArr[i]+" ");
		}
	}

	public static void main(String[] args) {
		int arr[] = {10,30,10,20,30,7};
		removeDuplicates(arr);
		

	}

}
