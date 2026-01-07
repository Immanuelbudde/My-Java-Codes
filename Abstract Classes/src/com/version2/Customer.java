package com.version2;
public class Customer {
	public void getFood(FoodOrder obj) {
		if(obj instanceof Zomato) {
			((Zomato)obj).zomatoOrder();
		}
		
		if(obj instanceof Swiggy) {
			((Swiggy)obj).swiggyOrder();
		}
		
		if(obj instanceof Kfc) {
			((Kfc)obj).kfcOrder();
		}
		
	}
}
