package com.version3;
public class Test {
	public static void main(String[] args) {
		
		MyThread obj = new MyThread();
		
		Thread t1 = new Thread(obj, "Gundoluu Sai Teja");
		Thread t2 = new Thread(obj, "Doosapati Arun");
		Thread t3 = new Thread(obj, "Venkata Varshit");
		
		t1.run();
		t2.run(); //we can not call it directly it'll goes to Waiting state or Blocked state
		t3.run(); // and it doesn't creates user defind thread
		
	}

}
