package com.version2;

import java.util.Scanner;

public class SwitchAlarm {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter day:");
		String day = scanner.nextLine();
		
		switch(day) {
			case "SAT DAY","SUN DAY":
				System.out.println("Wakeup at 10 AM");
				break;
			case "MON DAY","TUES DAY","WEDNES DAY","THUS DAY","FRI DAY":
				System.out.println("Wakeup at 6 AM");
				break;
			default:
				System.out.println("Enter valid day...");
		}

	}

}
