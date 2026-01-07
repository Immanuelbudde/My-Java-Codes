package com.streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class StreamExample {

	public static void main(String[] args) {
		String arr[] = {"Sleepy Varshith",null,"Bekkam Deepika",null,"Budde Vimala",null,"Juunu Uma"};
		
		List<String> list = Arrays.asList(arr);
		
		list.stream()
			.forEach((element) -> {System.out.print(element+" ");});
		
		System.out.println();
		
		list.stream()
			.filter((element) -> element != null)   //if we want to remove any elements means we use filter operation
			.forEach((element) -> {System.out.print(element+" ");});
		
		System.out.println();
		
		list.stream()
			.filter((element) -> element != null)
			.map((element) -> element.toUpperCase())  // if we want to perform any operation on each element means we use map operation
			.forEach((element) -> {System.out.print(element+" ");});
	
		System.out.println();
		
		
		list.stream()
			.filter((element) -> element != null)
			.sorted()
			.forEach((element) -> {System.out.print(element+" ");});
	
		System.out.println();
		
		
		list.stream()
			.filter((element) -> element != null)
			.sorted(Collections.reverseOrder())
			.forEach((element) -> {System.out.print(element+" ");});
	
		System.out.println();
	
	
	
		
		

	}

}
