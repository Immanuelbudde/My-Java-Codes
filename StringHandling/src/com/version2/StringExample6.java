package com.version2;
public class StringExample6 {
	public static void main(String[] args) {
		
		String names[] = {"Anand", "Arun","Deepika","Doopika","Chand","David","Varshitha","Varshith"};
		
		System.out.println("Names starts with A:");
		for(String name:names) {
			if(name.startsWith("A")) {
				System.out.println(name);
			}
		}
		
		System.out.println("Names ends with ka:");
		for(String name:names) {
			if(name.endsWith("ka")) {
				System.out.println(name);
			}
		}
		
		System.out.println("Names contains with shith:");
		for(String name:names) {
			if(name.contains("shith")) {
				System.out.println(name);
			}
		}

	}

}
