package com.pp;
public class ParameterPassing {
	int x;
	Student obj;
	public void changeX(int a) {
		x = a;
		x = x + 10;
		System.out.println("After calling ChangeX x value is "+x);
	}
	
	public void changeStudent(Student ref) {
		obj = ref;
		obj.age = obj.age + 20;
		System.out.println("After calling changeStudent obj values");
		obj.getDetails();
	}

}
