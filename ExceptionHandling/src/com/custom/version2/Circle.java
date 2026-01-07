package com.custom.version2;

public class Circle 
{
	private double radius;
	private static final double PI = 3.14;
	public Circle(double radius) 
	{
		this.radius=radius;
	}
	public void printArea() throws RadiusException {    //by using throws keyword we can throw any number of Exceptions it is used only in method signature it cannot be declared in inside of the method. throws exception is used throws Exception Classes
		if(radius < 0.0)
		{
			throw new RadiusException("Negative radius is not allowed");  //throw keyword is used in inside of the class it only accepts one Exception only it cannot be declared outside of the method. throw Exception is used throw Exception object 
		}
		else 
		{
			double area = PI * radius * radius;
			System.out.println("Area is :"+area);
		}
	}
	
	public void printPerimeter() throws RadiusException {
		if(radius < 0.0)
		{
			throw new RadiusException("Negative radius is not allowed");
		}
		else 
		{
			double pm = 2 * PI * radius;
			System.out.println("Area is :"+pm);
		}
	}

}
