package com.list;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample {

	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Anand");
		list.add("Immu");
		list.add("Kesava");
		list.add("Gowtham");
		
		System.out.println(list.get(0));
		System.out.println(list.get(2));
		
		System.out.println(list.getFirst());
		System.out.println(list.getLast());

	}

}
