package com.optional;

import java.util.Optional;

public class OptionalExample {
	public static void main(String[] args) {
		
		String arr[] = {null, "Kesava", "Uma", null, "Budde Vimala", null, "Gowtham"};
		
//		for(String x : arr) {
//			try {
//				System.out.println(x.toUpperCase());
//			}
//			catch(NullPointerException e) {
//				System.out.println("Null value found");
//			}
//		}
//		
//		for(String x : arr) {
//			if(x != null){
//				System.out.println(x.toUpperCase());
//			}
//			else{
//				System.out.println("Null value found");
//			}
//		}
		
		for(String x : arr) {
			Optional<String> optional = Optional.ofNullable(x);
			optional.ifPresentOrElse((value) -> System.out.println(value.toUpperCase()), ()-> System.out.println("Null value found"));
		}

	}

}
