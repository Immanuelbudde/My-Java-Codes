package com.prac;

public class House {
	
	String housecol;
	int numrooms;
	int numfloors;
	String housearea;
	String ownername;
	
	public House(String A, int B, int C, String D, String E) {
		housecol = A;
		numrooms = B;
		numfloors = C;
		housearea = D;
		ownername = E;
	}
	
	public void getHouseDetails() {
		System.out.println("House Color: "+housecol);
		System.out.println("No of Rooms: "+numrooms);
		System.out.println("No of Floors: "+numfloors);
		System.out.println("House Area: "+housearea);
		System.out.println("Owner: "+ownername);
	}
	
	

}
