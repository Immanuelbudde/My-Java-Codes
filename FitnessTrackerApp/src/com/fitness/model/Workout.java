package com.fitness.model;
public abstract class Workout{
	private String workoutType;
	private double duration;
	private double caloriesBurned;
	public Workout(String workout_type, double duration, double calories_burned) {
		super();
		this.workoutType = workout_type;
		this.duration = duration;
		this.caloriesBurned = calories_burned;
	}
	public String getWorkout_type() {
		return workoutType;
	}
	public void setWorkout_type(String workout_type) {
		this.workoutType = workout_type;
	}
	public double getDuration() {
		return duration;
	}
	public void setDuration(double duration) {
		this.duration = duration;
	}
	public double getCalories_burned() {
		return caloriesBurned;
	}
	public void setCalories_burned(double calories_burned) {
		this.caloriesBurned = calories_burned;
	}
	@Override
	public String toString() {
		return "Workout [workout_type=" + workoutType + ", duration=" + duration
				+ ", calories_burned=" + caloriesBurned + "]";
	}
	public abstract void Calories(double calories);
	
}
