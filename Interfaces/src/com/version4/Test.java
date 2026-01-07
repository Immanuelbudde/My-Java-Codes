package com.version4;

public class Test {
	public static void main(String[] args) {
		Walkable obj1 = new Human();
		Jumpable obj2 = new Human();
		Swimmable obj3 = new Human();
		
		obj1.walk();
		obj2.jump();
		obj3.swim();
		
		System.out.println("-------------------------------");
		
		Walkable obj4 = new Parrot();
		Flyable obj5 = new Parrot();
		
		obj4.walk();
		obj5.fly();
		
		System.out.println("-------------------------------");
		
		Jumpable obj6 = new Frog();
		Swimmable obj7 = new Frog();
		
		obj6.jump();
		obj7.swim();
		
		System.out.println("-------------------------------");
		
	}

}
