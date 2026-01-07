package com.version1;
public class Employee {
	private int id;
	private String name;
	private double salary;
	public void setId(int id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	public void getDetails() {
		System.out.println(id+" "+name+" "+salary);
	}

}
