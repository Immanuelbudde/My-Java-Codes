package com.map;

import java.util.HashMap;
import java.util.Map;

public class EntryMapExample {
	public static void main(String[] args) {
		
		Map<String, String> map = new HashMap<String, String>();
		map.put("21QU1A1299", "Anandh kumar");
		map.put("21QU1A1244", "Budde Varshith");
		map.put("21QU1A1266", "Gandepalli Sai Teja");
		map.put("21QU1A1288", "Bekkam Kesava");
		
		System.out.println(map);
		
		for(Map.Entry<String, String> entry : map.entrySet()) {
			System.out.println(entry.getKey () + entry.getValue());
		}
	}

}
