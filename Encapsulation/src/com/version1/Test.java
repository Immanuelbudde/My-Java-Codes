package com.version1;

public class Test {

	public static void main(String[] args) {
		Employee obj = new Employee();
		obj.getDetails();
		
		obj.setId (22);
		obj.setName ("Immuo");
		obj.setSalary (100000);
		
		obj.getDetails();

	}

}
