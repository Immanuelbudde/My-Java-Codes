package com.queue;
import java.util.PriorityQueue;
public class PriorityQueueExample {
	public static void main(String[] args) {
		PriorityQueue<Integer> queue = new PriorityQueue<Integer>();
		queue.add(79);
		queue.add(81);
		queue.add(96);
		queue.add(-11);
		queue.add(13);
		queue.add(56);
		
		while(queue.size()>0) {
			System.out.println(queue.remove());
		}
	}
}
	
	
