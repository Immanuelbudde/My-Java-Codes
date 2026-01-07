package com.version5;

public class Employee 
{
	int id;
	String name;
	double salary;
	public Employee(){
		this(15,"immu",4848);
		System.out.println("object created");
	}
	public Employee(int id, String name, double salary) {
		this(15,"immu");
		System.out.println("3 parameter constructor called");
		
	}
	public Employee(int id, String name) {
		
		System.out.println("2 parameter constructor called");
		
	}
}