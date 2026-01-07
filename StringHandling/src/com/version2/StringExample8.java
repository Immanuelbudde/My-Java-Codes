package com.version2;
public class StringExample8 {
	public static void main(String[] args) {
		String name = "Gundolu Gnana Deepika Deepika from Gundolu";
		
		System.out.println(name.indexOf("Gnana"));
		
		System.out.println(name.indexOf("Gundolu"));
		
		System.out.println(name.lastIndexOf("Gundolu"));
		
		System.out.println(name.indexOf("Deepika"));
		
		System.out.println(name.lastIndexOf("Deepika"));
		
		String names[] = name.split(" ");
		
		for(String x : names) {
			if(name.indexOf(x) == name.lastIndexOf(x)) {
				System.out.println(x);
			}
		}
		
		

	}

}
