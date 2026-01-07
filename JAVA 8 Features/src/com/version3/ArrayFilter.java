package com.version3;

public class ArrayFilter {
	public static void doFilter(int arr[], Filter obj) {
		for(int x : arr) {
			if(obj.filter(x)) {
				System.out.print(x+" ");
			}
		}
	}
}
