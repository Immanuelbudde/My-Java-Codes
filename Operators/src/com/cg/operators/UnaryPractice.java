package com.cg.operators;

public class UnaryPractice {

	public static void main(String[] args) {
		int x = 50;
		int y = 50;
		          // 50  +  49   
		int result = x++ + --y + --x + y-- + x++ - ++y + ++x + y-- + x-- + ++y;
		
		System.out.println(result);

	}

}
