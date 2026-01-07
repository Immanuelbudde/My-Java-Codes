package com.list;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample9 {

	public static void main(String[] args) {
		
		List<String> list = new ArrayList<String>();
		list.add("Anand");//0
		list.add("Immu");//1
		list.add("Kesava");//2
		list.add("Gowtham");//3
		list.add("Immu");//4
		
		System.out.println(list.contains("Mahitha"));
		System.out.println(list.contains("Kesava"));

	}

}
