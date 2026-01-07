package com.pg;
public class Student {
	private String name;
	private int age;
	private double ssc;
	private double inter;
	private double btech;
	public Student(String name, int age, double ssc, double inter, double btech) {
		super();
		this.name = name;
		this.age = age;
		this.ssc = ssc;
		this.inter = inter;
		this.btech = btech;
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", ssc=" + ssc + ", inter=" + inter + ", btech=" + btech
				+ "]";
	}
	
	
}
