package com.recursion;

public class Fibonacci {
	public static int fibo(int n) {
		if(n==0 || n==1) {
			return 1;
		}else {
			return fibo(n-2) + fibo(n-1);
		}
	}
	public static void main(String[] args) {
		for(int i=0; i<10; i++) {
			System.out.print(fibo(i)+" ");
		}
	}

}
