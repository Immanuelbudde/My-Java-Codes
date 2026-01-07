package com.cg.variable;

public class Test {

	public static void main(String[] args) {
		Employee obj1 = new Employee();
		Employee obj2 = new Employee();
		
		Employee.company = "HCL IT solutions";
		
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
