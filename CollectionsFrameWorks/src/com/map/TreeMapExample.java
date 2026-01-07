package com.map;

import java.util.TreeMap;
import java.util.Map;

public class TreeMapExample {
	public static void main(String[] args) {
		
		Map<String, String> map = new TreeMap<String, String>();
		map.put("21QU1A1299", "Anandh kumar");
		map.put("21QU1A1244", "Budde Varshith");
		map.put("21QU1A1266", "Gandepalli Sai Teja");
		map.put("21QU1A1288", "Bekkam Kesava");
		
//		map.put(null, "ABC");
//		map.put(null, "XYZ"); // TreeMap doesn't allow null
		
		map.put("21QU1A1222",null);
		map.put("21QU1A1277",null);
		
		System.out.println(map);
		
		System.out.println(map.keySet());
		
		System.out.println(map.values());
		
		map.replace("21QU1A1222", "Venna Vimala");
		
		map.replace("21QU1A1277", "Palagudu Sai Teja");
		
		System.out.println(map.containsKey("21QU1A1290"));
		
		System.out.println(map.containsValue("Palagudu Sai Teja"));
		
		System.out.println(map.get("21QU1A1277"));
		
		map.remove("21QU1A1277");
		
		System.out.println(map);
		
		System.out.println(map.isEmpty());
		map.clear();
		System.out.println(map.isEmpty());

	}

}
