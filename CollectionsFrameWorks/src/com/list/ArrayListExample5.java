package com.list;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample5 {

	public static void main(String[] args) {
		
		List<String> list = new ArrayList<String>();
		list.add("Anand");//0
		list.add("Immu");//1
		list.add("Kesava");//2
		list.add("Gowtham");//3
		
//		list.remove(1);
//		list.remove("Gowtham");
		
		list.remove("Gowtham");
		list.remove(1);
		
		
		
		for(String x : list) {
			System.out.print(x+", ");
		}

	}

}
