package com.version3;
public class MyThread implements Runnable{
	@Override
	public void run() {
		String name = Thread.currentThread().getName();
		System.out.println(name+ " Is Executing**");
	}
	
}
