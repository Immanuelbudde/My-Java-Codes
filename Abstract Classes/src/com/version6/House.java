package com.version6;
public abstract class House {
	public final void BuildHouse() {
		buildBasement();
		buildPillarsWalls();
		buildWindows();
		System.out.println("Building House is completed");
		System.out.println("**********************************");
	}
	
	public final void buildBasement() {
		System.out.println("Building the Basement with cement");
	}
	
	public abstract void buildPillarsWalls();
	
	public final void buildWindows() {
		System.out.println("Windows with glass");
	}
}
