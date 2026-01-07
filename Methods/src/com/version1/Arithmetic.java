package com.version1;

import java.util.Scanner;

public class Arithmetic {
	int x,y,z;
	Scanner obj = new Scanner(System.in);
	public void add() {  //Without return type and Without Parameters
		System.out.println("Enter x value");
		x= obj.nextInt();
		System.out.println("Enter y value");
		y= obj.nextInt();
		z = x+y;
		System.out.println("Addition is "+z);
	}
	public void sub(int a, int b) { //Without return type and With Parameters
		x = a;
		y =b;
		z = x-y;
		System.out.println("Subtraction is "+z);
		
	}
	public int mul() { //With return type and Without Parameters
		System.out.println("Enter x value");
		x= obj.nextInt();
		System.out.println("Enter y value");
		y= obj.nextInt();
		z = x*y;
		return z;
		
	}
	public int div(int a, int b) { //With return type and With Parameters
		x = a;
		y =b;
		z = x/y;
		return z;
		
	
	}
	public static void main(String[] args) {

	}

}
