package com.set;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetExample {
	public static void main(String[] args) {
		Set<String> set = new LinkedHashSet<String>();
		set.add("Gandepalli Sai Teja");
		set.add("Sanaka Varshith Reddy");
		set.add(null);
		set.add("Thiriveedi Lohitha");
		set.add("Budde Arun");
		set.add("Venna Umesh");
		set.add(null);
		
		for(String x : set) {
			System.out.print(x+", ");
		}
		
		System.out.println();
		System.out.println(set.contains("Doopika"));
		
		System.out.println(set.isEmpty());
		
		System.out.println(set.size());
		
		System.out.println(set.remove(null));
		
		System.out.println(set.size());
		
		set.clear();
		
		System.out.println(set.isEmpty());


	}

}
