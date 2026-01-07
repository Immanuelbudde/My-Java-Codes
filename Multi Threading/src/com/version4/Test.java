package com.version4;
public class Test {
	public static void main(String[] args) {
		
		MyThread obj = new MyThread();
		
		Thread t1 = new Thread(obj, "Gundoluu Sai Teja");
		Thread t2 = new Thread(obj, "Doosapati Arun");
		Thread t3 = new Thread(obj, "Venkata Varshit");
		
		t1.setPriority(Thread.MIN_PRIORITY); //1
		t2.setPriority(Thread.NORM_PRIORITY); //5
		t3.setPriority(Thread.MAX_PRIORITY); //10
		
		t1.start();
		t2.start();
		t3.start();
		

	}

}
