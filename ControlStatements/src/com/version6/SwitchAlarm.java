package com.version6;

import java.util.Scanner;

public class SwitchAlarm {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter day:");
		String day = scanner.nextLine();
		
		String result = "";
		
		result = switch(day) {
			case "SAT DAY","SUN DAY": yield
				 "Wakeup at 10 AM";
			case "MON DAY","TUES DAY","WEDNES DAY","THUS DAY","FRI DAY": yield
				 "Wakeup at 6 AM";
			default: yield
				"Enter valid day...";
		};
		System.out.println(result);

	}

}
