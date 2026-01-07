package com.fitness.view;

import java.util.Scanner;

import com.fitness.controller.WorkoutGoals;

public class FitnessTrackerApp {
	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		WorkoutGoals tracker = new WorkoutGoals();
		
		while(true) {
			System.out.println("***********************");
			System.out.println("***********************");
			System.out.println("*** 1. Create a User ***");
			System.out.println("*** 2. Add Workout ***");
			System.out.println("*** 3. Add Calories ***");
			System.out.println("*** 4. View Progess ***");
			System.out.println("**** 5. Set Goals ****");
			System.out.println("******* 6. Exit *******");
			System.out.println("***********************");
			System.out.println("***********************");
			
			int choice = obj.nextInt();
			
			switch(choice) {
			case 1:
				System.out.println("Enter User id:");
				int id = obj.nextInt();
				System.out.println("Enter User name:");
				String name = obj.next();
				System.out.println("Enter User age:");
				int age = obj.nextInt();
				System.out.println("Enter User Weight:");
				double weight = obj.nextDouble();
			}
			
		}
	}

}
