package com.version2;

public class Test {

	public static void main(String[] args) {
		Arithmetic obj = (int a,int b) ->{return a*a + b*b;};
		
		int result = ArithmeticImpl.doOperations(10, 20, (x,y)->{return x+y;});
		System.out.println(result);
		
		result = ArithmeticImpl.doOperations(-5, -10, (x,y)->{return x-y;});
		System.out.println(result);
		
		result = ArithmeticImpl.doOperations(-5, -10, (x,y)->{return x*y;});
		System.out.println(result);
		
		result = ArithmeticImpl.doOperations(15, 10, (x,y)->{return x*x-y*y;});
		System.out.println(result);
		
		result = ArithmeticImpl.doOperations(-5, -10, (x,y)->{return x*x+y*y;});
		System.out.println(result);

	}
}
