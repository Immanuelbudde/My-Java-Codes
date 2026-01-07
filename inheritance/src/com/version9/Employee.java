package com.version9;
public class Employee {
	private int id;
	private String name;
	private double salary;
	
	public Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	@Override
	public boolean equals(Object object) {
		if(object == null) {
			return false;
		}
		else if(this.getClass() != object.getClass()) {
			return false;
		}else {
			Employee obj2 = (Employee)object;
			if(this.id == obj2.id && this.name == obj2.name && this.salary == obj2.salary) {
				return true;
			}else {
				return false;
			}
		}
	}
}
