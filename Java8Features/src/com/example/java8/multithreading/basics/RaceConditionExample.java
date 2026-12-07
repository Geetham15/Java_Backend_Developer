package com.example.java8.multithreading.basics;

public class RaceConditionExample {

	static int counter = 0;
	public static void main(String[] args) throws InterruptedException {

		Runnable task = () -> {
			for(int i = 0; i < 1000; i++) {
				counter++; // is not one atomic operation. It involves reading the value, incrementing it and
			}	// writing it back. Two threads can interfere with each other. This is called race condition 
		};		// or lost update.
		
		Thread t1 = new Thread(task, "Thread 1");
		Thread t2 = new Thread(task, "Thread 2");
		
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		
		System.out.println("Counter: " + counter);
	}

}
