package com.assertt;
public class Factorial {
	public static int getFactorial(int number) {
		assert number >= 0;
		if(number ==0 || number ==1) {
			return 1;
		}else {
			return number * getFactorial(number-1);
		}
	}

}
