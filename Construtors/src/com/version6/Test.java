package com.version6;
public class Test 
{
	public static void main(String[] args) {
		Employee obj1= new Employee(101, "immu", 50000);
		
		Employee obj2 = obj1; //shallow copy
		
		obj2.id = 501;
		
		obj1.getDetails();
		obj2.getDetails();
	}
}