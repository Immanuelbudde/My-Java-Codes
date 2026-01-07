package com.custom.version1;

public class Circle {
	private double radius;
	private static final double PI = 3.14;
	public Circle(double radius) {
		this.radius=radius;
	}
	public void printArea(){
		if(radius < 0.0){
			try{
				throw new RadiusException("Negative radius is not allowed");
			}
			catch(RadiusException e){
				System.out.println(e);
			}
		}
		else{
			double area = PI * radius * radius;
			System.out.println("Area is :"+area);
		}
	}
	
	public void printPerimeter(){
		if(radius < 0.0){
			try{
				throw new RadiusException("Negative radius is not allowed");
			}
			catch(RadiusException e){
				System.out.println(e);
			}
		}
		else{
			double pm = 2 * PI * radius;
			System.out.println("Area is :"+pm);
		}
	}

}
