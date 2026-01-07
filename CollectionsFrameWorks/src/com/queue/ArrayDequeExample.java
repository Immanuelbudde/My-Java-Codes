package com.queue;

import java.util.ArrayDeque;

public class ArrayDequeExample {
	public static void main(String[] args) {
		
		ArrayDeque<Integer> deque = new ArrayDeque<Integer>();
		deque.add(30);
		deque.addFirst(40);
		deque.addFirst(120);
		deque.add(140);
		deque.addFirst(240);
		deque.addFirst(350);
		deque.add(150);
		deque.remove();
		deque.removeLast();
		deque.removeLast();
		deque.addFirst(450);
		deque.add(650);
		deque.remove();
		deque.removeLast();
		
		for(Integer x : deque) {
			System.out.println(x);
		}
		

	}

}
