package com.list;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample3 {

	public static void main(String[] args) {
	    List<String> list = new ArrayList<String>();
		list.add("Anand");  //0
		list.add("Kesav");  //1
		list.add("Immu");    //2
		list.add("Gowtham");  //3
		list.add(1,"sai teja");   //it becomes the first position element
		list.addFirst("doopika");
		
		
//		System.out.println(list);
		
		for(String x : list) {
			System.out.print(x+", ");
		}
		
	}
}