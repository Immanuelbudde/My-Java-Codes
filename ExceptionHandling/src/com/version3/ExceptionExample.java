package com.version3;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionExample {
	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		try {
			System.out.println("Enter a value");
			int a = obj.nextInt();
			System.out.println("Enter b value");
			int b = obj.nextInt();
			int c = a/b;
			System.out.println(c);
		}
		catch(ArithmeticException e) {
			System.out.println("Hello don't enter b value as 0");
		}catch(InputMismatchException e) {
			System.out.println("Hello please check the input");
		}catch(Exception e) {
			System.out.println(e);
		}finally {
			obj.close();
			System.out.println("Scanner closed");
		}

	}

}
