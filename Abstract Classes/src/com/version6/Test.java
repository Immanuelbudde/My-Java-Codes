package com.version6;
public class Test {
	public static void main(String[] args) {
		House ConcreteHouse = new ConcreteHouse();
		ConcreteHouse.BuildHouse();
		
		House WoodenHouse = new WoodenHouse();
		WoodenHouse.BuildHouse();
		
		House GlassHouse = new GlassHouse();
		GlassHouse.BuildHouse();

	}

}
