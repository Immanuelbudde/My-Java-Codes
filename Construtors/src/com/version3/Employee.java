package com.version3;

public class Employee 
{
	int id;
	String name;
	double salary;
	public Employee(){
		System.out.println("object created");
	}
	public Employee(int x, String y, double z) {
		id = x;
		name = y;
		salary = z;
	}
	public void getDetails()
	{
		System.out.println(id+" "+name+" "+salary);
	}
}