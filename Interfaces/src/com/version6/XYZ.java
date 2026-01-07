package com.version6;
public class XYZ implements AAA, BBB{
	@Override
	public void show() {
		System.out.println("show from XYZ");
		
	}

	@Override
	public void display() {
		AAA.super.display();
		BBB.super.display();
		System.out.println("display from XYZ");
	}
	

}


