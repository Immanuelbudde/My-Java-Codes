package com.custom.stream;

import java.util.TreeSet;

public class TreeSetTest {
	public static void main(String[] args) {
		
//		TreeSet<Employee> set = new TreeSet<Employee>(new IDComparator());
		TreeSet<Employee> set = new TreeSet<Employee>(new SalaryComparator());
		set.add(new Employee(555,"Anand Kumar",55000.00, 23, "Hydrabad"));
		set.add(new Employee(111,"Budde Vimala",45000.00, 45, "Assam"));
		set.add(new Employee(666,"Dosapati Immu",35000.00, 54, "Bihar"));
		set.add(new Employee(101,"Perivemula Kesava",25000.00, 34, "Assam"));
		set.add(new Employee(444,"Bagepalli Vyshnavi",15000.00, 32, "Hydrabad"));
		set.add(new Employee(333,"Junnu Doopika",65000.00, 62, "Hydrabad"));
		set.add(new Employee(777,"Gundepalli Pruvdhvi",95000.00, 54, "Bihar"));
		set.add(new Employee(125,"Arepalli",67000.00, 42, "Assam"));
		set.add(new Employee(254,"Garre Thanishq",77000.00, 37, "Hydrabad"));
		
		set.stream()
			.forEach((employee) -> System.out.println(employee));
		
		System.out.println("========Employees who's Age is less than 40=======");
		
		set.stream()
			.filter((employee) -> employee.getAge() <=40)
			.forEach((employee) -> System.out.println(employee));
		
		System.out.println("======Employees who's Salary is more than 65000======");
		
		set.stream()
			.filter((employee) -> employee.getSalary() >= 65000)
			.forEach((employee) -> System.out.println(employee));
		
		System.out.println("=======Top 3 Employees who's Salary is more========");
		
		set.stream()
			.limit(3)
			.forEach((employee) -> System.out.println(employee));

	}

}
