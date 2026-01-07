package com.loops;

import java.util.Scanner;

public class WhileExample {

	public static void main(String[] args) {
		Scanner scanner = new Scanner (System.in);
		while(true) {
			System.out.println("Enter your name to get wishes");
			System.out.println("Enter your EXIT to exit from program");
			String msg = scanner.nextLine();
			if(msg.equals("EXIT")) {
				break;
			}else {
				System.out.println("Hello "+msg+" How are you......");
			}
		}

	}

}
