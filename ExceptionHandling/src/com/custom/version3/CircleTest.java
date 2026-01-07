package com.custom.version3;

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
			System.out.println(e.getMessage());
			System.out.println();
			
			e.printStackTrace();
			System.out.println();
			
			System.err.println(e.getMessage());  //to display error message in red color

			
		}
	}

}
