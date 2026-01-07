package com.version9;

import java.util.Scanner;

public class Test {
	public static void main(String[] args) {
		Employee obj1 = new Employee(101, "Immuoo", 40000);
		Employee obj2 = new Employee(101, "Immuoo", 40000);
		
		System.out.println(obj1.equals(obj2));
		
		System.out.println(obj1.equals(null));
		
		Scanner obj = new Scanner(System.in);
		
		System.out.println(obj1.equals(obj));
	}
}

