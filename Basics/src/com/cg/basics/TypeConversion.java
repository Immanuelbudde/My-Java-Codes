package com.cg.basics;
public class TypeConversion {
	public static void main(String[] args) {
		
		int x = 154; // int is 4 bytes
		
		short y = (short)x; // short is 2 bytes // Here we are trying to store 4 bytes int into 2 bytes short it's not possible, so we are using 'implicit TypeConversion' to store.
		
		int a = 484; // int is 4 bytes
		
		double b = a; // double is 8 bytes // Here we are trying to store 4 bytes int into 8 bytes double it's possible, so automatically done by compiler. 'Explicit TypeConversion'.
		
		System.out.println(y+" "+b);
		
	}

}
