package com.version2;
public class SBExample3 {
	public static void main(String[] args) {
		
		StringBuffer sb1 = new StringBuffer("Venna Junnu Varshith");
		
		sb1.replace(6, 11, "Sleepyy");
		
		System.out.println(sb1);
		
		StringBuffer sb2 = new StringBuffer("Immu Immanuel");
		
		sb2.replace(0, 4, "Budde");
		
		System.out.println(sb2);

	}

}
