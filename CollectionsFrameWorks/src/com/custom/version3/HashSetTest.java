package com.custom.version3;

import java.util.LinkedHashSet;

public class HashSetTest {
	public static void main(String[] args) {
		

		LinkedHashSet<Employee> set = new LinkedHashSet<Employee>();
		set.add(new Employee(555,"Anand Kumar",55000.00));
		set.add(new Employee(111,"Budde Vimala",45000.00));
		set.add(new Employee(666,"Dosapati Immu",35000.00));
		set.add(new Employee(101,"Perivemula Kesava",25000.00));
		set.add(new Employee(444,"Bagepalli Vyshnavi",15000.00));
		set.add(new Employee(333,"Junnupala Junnu",65000.00));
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
