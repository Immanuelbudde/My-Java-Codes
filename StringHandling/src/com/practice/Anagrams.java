package com.practice;
import java.util.Arrays;
public class Anagrams 
{	
	public static void checkAnagrams(String input1, String input2) {
		if(input1.length() != input2.length()) {
			System.out.println("not ANamgrams");
			return;
		}
		input1 = input1.toUpperCase();
		input2 = input2.toUpperCase();
		
		char arr1[] = input1.toCharArray();
		char arr2[] = input2.toCharArray();
		
		
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		
		System.out.println(Arrays.equals(arr1, arr2));	
	}

	public static void main(String[] args) {
		
		checkAnagrams("Heart","earth");
		
		checkAnagrams("silent","listen");
		
		checkAnagrams("silent","earth");
		
		
		

	}

}
