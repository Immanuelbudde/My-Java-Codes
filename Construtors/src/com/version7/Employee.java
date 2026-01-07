package com.version7;

public class Employee 
{
	int id;
	String name;
	double salary;

	public Employee(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	public Employee(Employee emp) {
		this.name = emp.name;
		this.salary = emp.salary;
		
	}
	public void getDetails()
	{
		System.out.println(id+" "+name+" "+salary);
	}
}