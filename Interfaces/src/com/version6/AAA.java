package com.version6;
public interface AAA {
	void show();
	default void display() {
		System.out.println("display form AAA");
	}
	
	static void clear() {
		System.out.println("Clear from AAA");
	}

}
