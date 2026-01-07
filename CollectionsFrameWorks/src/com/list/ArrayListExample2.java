package com.list;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample2 {

	public static void main(String[] args) {
		
		List<String> list = new ArrayList<String>();
		list.add("Anand");
		list.add("Immu");
		list.add("Kesava");
		list.add("Gowtham");
		list.add("Anand");
		list.add("Immu");
		list.add("Kesava");
		list.add("Gowtham");
		
		for(String x : list) {
			System.out.print(x+", ");
		}

	}

}
