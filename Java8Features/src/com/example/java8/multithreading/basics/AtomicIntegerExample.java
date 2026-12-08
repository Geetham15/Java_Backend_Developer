package com.example.java8.multithreading.basics;

import java.util.concurrent.atomic.AtomicInteger;

//Allow us to perform thread safe operations on integer without explicitly using synchronized.
public class AtomicIntegerExample {

	static AtomicInteger counter = new AtomicInteger(0);
	
	public static void main(String[] args) throws InterruptedException {
		
		Runnable task = () -> {
			for(int i=0; i<1000;i++) {
				counter.incrementAndGet(); //increment and return new value
			}
		};
		
		Thread t1 = new Thread(task);
		Thread t2 = new Thread(task);
		
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		
		System.out.println("Counter: " + counter);
	}

}
/*
	Method							Purpose
	------------------------------------------------------
	get()							Returns current value
	set(value)						Updates the value
	incrementAndGet()				Increments and returns new value
	getAndIncrement()				Returns old value, then increments
	decrementAndGet()				Decrements and returns new value
	addAndGet(value)				Adds value and returns new value
	compareAndSet(expected, update)	Updates only if current value matches expected
	
	AtomicInteger										synchronized
	---------------------------------------------------------------------------
	Provides atomic operations						Provides mutual exclusion
	Uses compare-and-set techniques 				Uses monitor locking
	internally for common operations				
	Useful for counters and simple shared updates	Useful for protecting multiple related operations
	Does not require explicit synchronized blocks	Requires synchronized methods or blocks
	*/