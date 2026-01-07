package com.version2;
public class Test 
{
	public static void main(String[] args) 
	{
		Employee obj1= new Employee();
		obj1.getDetails();	
		obj1.id=101;
		obj1.name="sai";
		obj1.salary=45000.00;
		obj1.getDetails();
	}
}