package com.loops;

public class WhileDoWhile {

	public static void main(String[] args) {
		int x = 0;
		while (x>0) {
			System.out.println("I am in while loop");
			x++;
		}
		
		int y = 0;
		do {
			System.out.println("I am in do-while loop");
			y--;
		}while(y > 0);
	}

}
