package com.version6;
public interface BBB {
	void show();
	default void display() {
		System.out.println("display form BBB");
	}
	
	static void clear() {
		System.out.println("Clear from BBB");
	}

}
