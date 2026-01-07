package com.version5;
public interface University {
	void inTake();
	default void questionPaper() {
		System.out.println("****QP from University****");
	}
	
	static void sfRatio() {
		System.out.println("****1:20(Faculty:Student)****");
	}

}
