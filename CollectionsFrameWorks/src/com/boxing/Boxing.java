package com.boxing;
public class Boxing {
	public static void main(String[] args) {
		
		int x = 10; //Primitive type
		
		//Integer i = (Integer)x; //Wrapper type
		
		Integer i = x; //Wrapper type Auto Boxing
		
		
		Integer obj = new Integer(200); //Wrapper type
		
		//int y = (int)obj; //Primitive type
		
		int y = obj; //Primitive type Auto Unboxing

	}

}
