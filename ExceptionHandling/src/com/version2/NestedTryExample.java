package com.version2;
public class NestedTryExample {
	public static void main(String[] args) {
		
		String names[] = {"Tanishq Prajapathi", null,"Vyshnavi Gundolu", null,"Budde Vimala",null,"Paladugu Sai Teja", null, "Uma Thiriveedi",null, "Arun Dosapati"};
		
		for(String name: names) {
			try {
				System.out.println(name.toUpperCase());
				try {
					System.out.println(name.charAt(15));
				}
				catch(StringIndexOutOfBoundsException e) {
					System.out.println("**No 15th index found**");
				}
			}
			catch(NullPointerException e) {
				System.out.println("Null value found");
			}
		}

	}

}
