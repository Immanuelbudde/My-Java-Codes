package com.cg.variable.local;

public class Circle {
	double radius;
	static final double PI =3.14;
	public void getPeriMetere() {
		double pm = 2 * PI * radius;
		System.out.println("Perimeter is "+pm);
	}
	public void getArea() {
		double area = PI * radius *radius;
		System.out.println("Area is "+area);
	}

}
