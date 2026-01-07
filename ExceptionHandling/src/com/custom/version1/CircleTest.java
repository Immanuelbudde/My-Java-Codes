package com.custom.version1;

public class CircleTest {

	public static void main(String[] args) {
		Circle obj1 = new Circle(3.5);
		obj1.printArea();
		obj1.printPerimeter();
		
		Circle obj2 = new Circle(-3.5);
		obj2.printArea();
		obj2.printPerimeter();
	}

}
