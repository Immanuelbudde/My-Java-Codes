package com.version1;

import java.util.Scanner;

public class SwitchAlarm {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter day:");
		String day = scanner.nextLine();
		
		switch(day) {
			case "Sunday":
				System.out.println("Wakeup at 10 AM");
				break;
			case "MON DAY":
				System.out.println("Wakeup at 6 AM");
				break;
			case "TUES DAY":
				System.out.println("Wakeup at 6 AM");
				break;
			case "WEDNES DAY":
				System.out.println("Wakeup at 6 AM");
				break;
			case "THUS DAY":
				System.out.println("Wakeup at 6 AM");
				break;
			case "FRI DAY":
				System.out.println("Wakeup at 6 AM");
				break;
			case "SAT DAY":
				System.out.println("Wakeup at 10 AM");
				break;
			default:
				System.out.println("Enter valid day...");
		}

	}

}
