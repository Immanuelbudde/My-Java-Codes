package com.version3;

public class Test {

	public static void main(String[] args) {
		int arr[]= {420,143,-11,-75,745,-23,96,14,523,-856,123,77,-99,225};
		
		ArrayFilter.doFilter(arr, (element) ->{return element <0;});
		System.out.println();
		
		ArrayFilter.doFilter(arr, (element) ->{return element >=0;});
		System.out.println();
		
		ArrayFilter.doFilter(arr, (element) ->{return element % 11 ==0;});
		System.out.println();
		
		ArrayFilter.doFilter(arr, (element) ->{return element %23 == 0;});
		System.out.println();

	}

}
