package com.version2;
public class StringExample1 {
	public static void main(String[] args) {
		
		String name = "Veera,Venkata,Kanaka,Maha,Varshith";
		
		int length = name.length();
		
		System.out.println(length);
		
		//String arr[] = name.split(" ");
		
		String arr[] = name.split(",");
		
		System.out.println(arr.length);
		
		for(String x : arr) {
			System.out.println(x);
		}

	}

}
