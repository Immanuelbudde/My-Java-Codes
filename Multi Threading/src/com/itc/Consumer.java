package com.itc;
public class Consumer extends Thread{
	private CubbyHole cb;
	public Consumer(CubbyHole cb) {
		super();
		this.cb = cb;
	}
	@Override
	public void run(){
		for(int i=1;i<=10;i++){
			int iteam=cb.get();
			System.out.println("consumer got an iteam"+iteam);
//				try {
//					Thread.sleep(1000);
//				} catch (InterruptedException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
		}
	}
	

}