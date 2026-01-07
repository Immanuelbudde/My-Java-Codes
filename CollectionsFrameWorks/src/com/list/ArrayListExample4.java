package com.list;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample4 {

	public static void main(String[] args) {
		
		List<String> list = new ArrayList<String>();
		list.add("Anand");
		list.add("Immu");
		list.add("Kesava");
		list.add("Gowtham");
		
		list.set(1, "Thiriveedi Kesava Arun");
		list.set(2, "Gundolu Varshith Prajapathii");
		
		for(String x : list) {
			System.out.print(x+", ");
		}

	}

}
