package com.version7;
public class Employee {
	private int id;
	private String name;
	private double salary;
	
	public Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	public void getDetails() {
		System.out.println(id+" "+name+" "+salary);
	}

}
