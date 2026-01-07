package com.version7;

public class Manager extends Employee{
	private String dop;
	public Manager(int id, String name, double salary, String dop) {
		super(id, name, salary); //Employee(int id, String name, double salary)
		this.dop = dop;
	}
	public void getDetails() {
		super.getDetails();
		System.out.println(dop);
	}
}
