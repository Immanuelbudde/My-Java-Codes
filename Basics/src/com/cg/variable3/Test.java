package com.cg.variable3;

public class Test {
	static {
		System.out.println("Hello Immanuel");
	}

	public static void main(String[] args) {
		Employee obj1 = new Employee();
		Employee obj2 = new Employee();
		
		obj1.name = "Immanuel";
		obj1.age = 23;
		obj1.salary = 25000;
		obj1.dept = "Java";
		
		
		obj2.name = "Immuo";
		obj2.age = 22;
		obj2.salary = 30000;
		obj2.dept = "Python";
	
		
		obj1.getDetails();
		obj2.getDetails();

	}

}
