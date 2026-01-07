package com.streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class StreamExample2 {

	public static void main(String[] args) {
		Integer arr[] = {14,333,420,-85,96,33,-45,7,12,18,-6,33,120,333,143,420};
		
		List<Integer> list = Arrays.asList(arr);
		
		list.stream()
			.forEach((number)->{System.out.print(number+" ");});
		
		System.out.println();
		
		list.stream()
			.distinct()
			.forEach((number)->{System.out.print(number+" ");});
	
		System.out.println();
		
		list.stream()
			.distinct()
			.sorted(Collections.reverseOrder())
			.forEach((number)->{System.out.print(number+" ");});

		System.out.println();
		
		
		list.stream()
			.distinct()
			.sorted(Collections.reverseOrder())
			.limit(3)
			.forEach((number)->{System.out.print(number+" ");});

		System.out.println();
		
		
		long count =list.stream()
			.distinct()
			.filter((number) -> number<0)	
			.count();
	
		System.out.println(count);


	}

}
