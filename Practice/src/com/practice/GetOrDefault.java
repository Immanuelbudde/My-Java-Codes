package com.practice;

import java.util.HashMap;
import java.util.Map;

public class GetOrDefault {
	public static void main(String[] args) {
		
		Map<Integer, String> map = new HashMap<Integer, String>();
		
		map.put(1,"ObjectOrientedProgramming");
		
		System.out.println(map.getOrDefault(map, "1"));

	}

}
