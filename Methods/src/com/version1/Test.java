package com.version1;

public class Test {
	public static void main(String[] args) {
		Arithmetic obj = new Arithmetic();
		
		int result = obj.mul();
		System.out.println("Multiplication is "+result);
		
		result = obj.div(10,50);
		System.out.println("Division is "+result);
	}

}
