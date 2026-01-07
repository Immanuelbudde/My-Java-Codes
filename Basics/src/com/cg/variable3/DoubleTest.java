package com.cg.variable3;

public class DoubleTest {

	public static void main(String[] args) {
		double x = 545.24855;
		String value = String.format("%.1f",x);
		System.out.println(value);
		
		double y = 1548.7123;
		double roundy = Math.round(y * 100.00) / 100.00;
		System.out.println(roundy);

	}

}
