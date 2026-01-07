package com.prac;

public class CarStore {
	
	String CarBrand;
	String CarModel;
	int Year;
	int Price;
	String Color;
	
	public CarStore(String A, String B, int C, int D, String E) {
		CarBrand = A;
		CarModel = B;
		Year = C;
		Price = D;
		Color = E;
	}
	
	public void getCarDetails() {
		System.out.println("Car Brand: "+CarBrand);
		System.out.println("Car Model: "+CarModel);
		System.out.println("Year: "+Year);
		System.out.println("Price: "+Price);
		System.out.println("Color: "+Color);
	}
	
	

}
