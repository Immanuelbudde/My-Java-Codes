package com.btech;
public class Student {
	private String name;
	private int age;
	private double ssc;
	private double inter;
	public Student(String name, int age, double ssc, double inter) {
		super();
		this.name = name;
		this.age = age;
		this.ssc = ssc;
		this.inter = inter;
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", ssc=" + ssc + ", inter=" + inter + "]";
	}
	
	
}
