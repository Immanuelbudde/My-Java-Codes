package com.cg.variable;
public class Employee {
	// we declared this inside of the class and outside of the method so this is called instance variable 
	
	// if we declare this inside the method then it is called as local variable
	
	String name; //instance variable
	int age; //instance variable
	String dept; //instance variable
	double salary; //instance variable
	static String company; //instance variable
	public void getDetails() {
		System.out.println(name+" "+age+" "+dept+" "+salary+" "+company);
	}
}
