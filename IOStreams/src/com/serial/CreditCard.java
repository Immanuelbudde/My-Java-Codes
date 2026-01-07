package com.serial;
import java.io.Serializable;
public class CreditCard implements Serializable{
	private String number;
	private String name;
	private int cvv;
	private transient int pin;
	public CreditCard(String number, String name, int cvv, int pin) {
		this.number = number;
		this.name = name;
		this.cvv = cvv;
		this.pin = pin;
	}
	@Override
	public String toString() {
		return "CreditCard [number=" + number + ", name=" + name + ", cvv=" + cvv + ", pin=" + pin + "]";
	}
	
}
