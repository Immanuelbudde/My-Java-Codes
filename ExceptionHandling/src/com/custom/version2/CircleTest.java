package com.custom.version2;

public class CircleTest {

	public static void main(String[] args) {   //calling method //caller
		
		
		Circle obj2 = new Circle(3.5);
		
		try 
		{
			obj2.printArea();            //called method //calle  
			obj2.printPerimeter();       //called method //calle  
		}
		catch(RadiusException e) 
		{
			System.out.println(e);
			
		}
	}

}
