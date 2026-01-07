package com.version1;
public class Test {
	public static void main(String[] args) {
		
		MyThread obj = new MyThread();
		
		Thread t1 = new Thread(obj, "Gundoluu Sai Teja");
		Thread t2 = new Thread(obj, "Doosapati Arun");
		Thread t3 = new Thread(obj, "Venkata Varshit");
		
		t1.start();
		t2.start();
		t3.start();
		

	}

}
