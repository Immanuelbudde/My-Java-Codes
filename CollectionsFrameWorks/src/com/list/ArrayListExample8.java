package com.list;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample8 {

	public static void main(String[] args) {
		
		List<String> list = new ArrayList<String>();
		list.add("Anand");//0
		list.add("Immu");//1
		list.add("Kesava");//2
		list.add("Gowtham");//3
		list.add("Immu");//4
		
		System.out.println(list.size());//5
		
		System.out.println(list.isEmpty());//False
		
		list.clear();
		
		System.out.println(list.isEmpty());//True

	}

}
