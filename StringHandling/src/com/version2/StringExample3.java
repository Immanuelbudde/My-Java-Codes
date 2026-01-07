package com.version2;
public class StringExample3 {
	public static void main(String[] args) {
		String subject = "Java Programming Language";
		
		System.out.println(subject.charAt(0));
		
		System.out.println(subject.charAt(10));
		
		System.out.println(subject.substring(5,10));//5 6 7 8 9

		System.out.println(subject.substring(0,4));// 0 1 2 3
		
		System.out.println(subject.substring(5));//5 6 7 8 9 10 11....

	}

}
