package com.version4;

import java.util.Scanner;

public class SwitchAlarm {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter day:");
		String day = scanner.nextLine();
		
		String result = "";
		
		switch(day) {
			case "SAT DAY","SUN DAY"->
				result = "Wakeup at 10 AM";
			case "MON DAY","TUES DAY","WEDNES DAY","THUS DAY","FRI DAY"->
				result = "Wakeup at 6 AM";
			default->
				result = "Enter valid day...";
		}
		System.out.println(result);

	}

}
