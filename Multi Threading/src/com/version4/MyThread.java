package com.version4;
public class MyThread implements Runnable{
	@Override
	public void run() {
		String name = Thread.currentThread().getName();
		int priority = Thread.currentThread().getPriority();
		System.out.println(name+ " Is Executing on Priority "+ priority);
	}
	
}
