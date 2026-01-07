package com.pp;

public class Test {

	public static void main(String[] args) {
		ParameterPassing pp = new ParameterPassing();
		int m = 40;
		System.out.println("Before calling changeX m value is "+m);
		pp.changeX(m);
		System.out.println("After calling changeX m value is "+m);
		System.out.println("====================================");
		
		Student stu = new Student();
		stu.id = 101;
		stu.name = "Immuoo";
		stu.age = 22;
		
		System.out.println("Before calling changeStudent stu values");
		stu.getDetails();
		
		pp.changeStudent(stu);
		
		System.out.println("After calling changeStudent stu values");
		stu.getDetails();
		

	}

}
