package com.list;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample7 {

	public static void main(String[] args) {
		
		List<String> list = new ArrayList<String>();
		list.add("Anand");//0
		list.add("Immu");//1
		list.add("Kesava");//2
		list.add("Gowtham");//3
		list.add("Immu");//4
		
		System.out.println(list.indexOf("Immu"));//1
		System.out.println(list.lastIndexOf("Immu"));//4
		System.out.println(list.indexOf("Doopika"));//-1
		
		for(String x : list) {
			if(list.indexOf(x) == list.lastIndexOf(x)) {
				System.out.print(x+", ");
			}
		}

	}

}
