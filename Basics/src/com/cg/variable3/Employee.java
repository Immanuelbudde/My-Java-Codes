package com.cg.variable3;
public class Employee {
	// we declared this inside of the class and outside of the method so this is called instance variable 
	
	// if we declare this inside the method then it is called as local variable
	
	String name; //instance variable
	int age; //instance variable
	String dept; //instance variable
	double salary; //instance variable
	static String company; //instance variable 
	static {
		company = "Codegnan It Solutions";
	}
	//when we don't want to change the value for any outcome that we already given, then we add final. it keeps our written code constant.
	public void getDetails() {
		System.out.println(name+" "+age+" "+dept+" "+salary+" "+company);
	}
}
