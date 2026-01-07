package com.version2;
public class StringExample7 {
	public static void main(String[] args) {
		
		String name1 = "Junnu Sai Teja";
		
		String name2 = "Junnu Sai Teja";
		
		String name3 = "JUNNU SAI TEJA";
		
		System.out.println(name1.compareTo(name3));
		
		System.out.println(name1.compareTo(name2));
		
		System.out.println(name1.compareToIgnoreCase(name3));
		

	}

}
