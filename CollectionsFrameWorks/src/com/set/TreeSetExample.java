package com.set;

import java.util.TreeSet;
import java.util.Collections;
import java.util.Set;

public class TreeSetExample {
	public static void main(String[] args) {
		//Set<String> set = new TreeSet<String>();
		Set<String> set = new TreeSet<String>(Collections.reverseOrder());
		set.add("Gandepalli Sai Teja");
		set.add("Sanaka Varshith Reddy");
		//set.add(null);
		set.add("Thiriveedi Lohitha");
		set.add("Budde Arun");
		set.add("Venna Umesh");
		//set.add(null);
		
		for(String x : set) {
			System.out.print(x+", ");
		}
		
		System.out.println();
		System.out.println(set.contains("Doopika"));
		
		System.out.println(set.isEmpty());
		
		System.out.println(set.size());
		
		System.out.println(set.remove("Gandepalli Sai Teja"));
		
		System.out.println(set.size());
		
		set.clear();
		
		System.out.println(set.isEmpty());


	}

}
