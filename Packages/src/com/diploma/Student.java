package com.diploma;
public class Student {
	private String name;
	private int age;
	private double ssc;
	
	
	public Student(String name, int age, double ssc) {
		super();
		this.name = name;
		this.age = age;
		this.ssc = ssc;
	}



	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", ssc=" + ssc + "]";
	}
	
	
}
