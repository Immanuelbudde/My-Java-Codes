package com.custom.version2;

import java.util.TreeSet;

public class TreeSetTest {
	public static void main(String[] args) {
		
//		TreeSet<Employee> set = new TreeSet<Employee>(new IDComparator());
		TreeSet<Employee> set = new TreeSet<Employee>(new SalaryComparator());
		set.add(new Employee(555,"Anand Kumar",55000.00));
		set.add(new Employee(111,"Budde Vimala",45000.00));
		set.add(new Employee(666,"Dosapati Immu",35000.00));
		set.add(new Employee(101,"Perivemula Kesava",25000.00));
		set.add(new Employee(444,"Bagepalli Vyshnavi",15000.00));
		set.add(new Employee(333,"Junnupala Junnu",65000.00));
		
		for(Employee obj: set) {
			System.out.println(obj);
		}

	}

}
