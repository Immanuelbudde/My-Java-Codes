package com.list;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListExample10 {
	public static void main(String[] args) {
		
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(-100);
		list.add(100);
		list.add(-200);
		list.add(500);
		list.add(-170);
		list.add(56);
		
		Collections.sort(list);
		
		for(int x : list) {
			System.out.print(x+", ");
		}
		
		Collections.reverse(list);
		
		System.out.println();
		
		for(int x : list) {
			System.out.print(x+", ");
		}
		

	}

}
