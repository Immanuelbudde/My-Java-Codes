package com.version6;
public class Test {
	public static void main(String[] args) {
		Employee obj = new Manager();
		obj.setId(111);
		obj.setName("Immuoo");
		obj.setSalary(40000);
		
		((Manager)obj).setDop("14/10/2024");
		
		System.out.println(obj.getId());
		System.out.println(obj.getName());
		System.out.println(obj.getSalary());
		System.out.println(((Manager)obj).getDop());
	}
}
