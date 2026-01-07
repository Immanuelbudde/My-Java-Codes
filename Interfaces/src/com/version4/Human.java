package com.version4;

public class Human implements Walkable, Jumpable, Swimmable{
	public void walk() {
		System.out.println("Human can walk");
	}
	
	public void jump() {
		System.out.println("Human can jump");
	}
	
	public void swim() {
		System.out.println("Human can swim");
	}

}
