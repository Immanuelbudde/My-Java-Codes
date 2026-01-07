package com.list;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample11 {

	public static void main(String[] args) {
		
		List<String> list1 = new ArrayList<String>();
		list1.add("Anand");
		list1.add("Immu");
		list1.add("Kesava");
		list1.add("Gowtham");
		
		List<String> list2 = new ArrayList<String>();
		System.out.println(list2.size());//0
		
		list2.addAll(list1);
		System.out.println(list2.size());//4

	}

}
