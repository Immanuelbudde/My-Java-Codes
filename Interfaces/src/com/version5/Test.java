package com.version5;
public class Test {
	public static void main(String[] args) {
		
		University obj;
		
		obj = new Affliated();
		obj.inTake();
		obj.questionPaper();
		University.sfRatio();
		
		System.out.println("--------------------------------");
		
		obj = new Autonomous();
		obj.inTake();
		obj.questionPaper();
		University.sfRatio();
		

	}

}
