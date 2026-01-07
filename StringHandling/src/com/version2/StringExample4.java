package com.version2;
public class StringExample4 {
	public static void main(String[] args) {
		
		String name1 = "Immanuel";//Literal
		
		String name2 = "Immanuel";//Literal
		
		
		String name3 = new String("Immuoo");//Object
		
		String name4 = new String("Immuoo");//Object
		
		System.out.println(name1 == name2);
		
		System.out.println(name1.equals(name2));
		
		System.out.println(name3 == name4);
		
		System.out.println(name3.equals(name4));

	}

}
