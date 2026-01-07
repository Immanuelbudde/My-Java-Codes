package com.recursion;

public class Factorail {
	public static int getFact(int n) {
		if(n==0 || n==1) {
			return 1;
		}else {
			return n * getFact(n-1);
		}
	}

}
