package com.fitness.model;
public class User {
	private int id;
	private String name;
	private int age;
	private double weight;
	public User(int id, String name, int age, double weight) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.weight = weight;
	}
	
	@Override
	public String toString() {
		return "User [id=" + id + ", name=" + name + ", age=" + age + ", weight=" + weight + "]";
	}
	
	

}
