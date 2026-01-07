package com.version2;

public class Test {

	public static void main(String[] args) {
		Employee obj = new Employee(111, "Varshithh", 60000);
		
		System.out.println(obj.getId());
		System.out.println(obj.getName());
		System.out.println(obj.getSalary());
		
		obj.setName("Varshith");
		obj.getDetails();

	}

}
