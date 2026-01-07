package com.sync;

public class Test {

	public static void main(String[] args) 
	{
		BookMyShow obj= new BookMyShow(1);
		Thread t1=new Thread(obj,"Deepika");
		Thread t2=new Thread(obj,"varshith");
		Thread t3=new Thread(obj,"gowtham");
		
		t1.start();
		t2.start();
		t3.start();
	}

}