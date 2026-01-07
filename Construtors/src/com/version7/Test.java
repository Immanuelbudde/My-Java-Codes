package com.version7;
public class Test 
{
	public static void main(String[] args) {
		Employee obj1= new Employee(101, "immu", 50000);
		
		Employee obj2 = new Employee(obj1); //deep copy
		
		obj2.id = 501;
		
		obj1.getDetails();
		obj2.getDetails();
	}
}