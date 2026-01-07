package com.version2;
public class SBExample2 {
	public static void main(String[] args) {
		
		StringBuffer sb1 = new StringBuffer("Gundolu Ganana Deaepika");
		
		sb1.deleteCharAt(9);
		
		sb1.deleteCharAt(16);
		
		System.out.println(sb1);
		
		StringBuffer sb2 = new StringBuffer("Paladugu Rocky Vimala");
		
		sb2.delete(9, 15);
		
		System.out.println(sb2);

	}

}
