package com.example.java8.multithreading.basics;
//Volatile - is a java keyword used in multithreading to ensure that changes made to a shared variable
//by one thread are visible to other threads.

//When one thread updates a volatile variable, other threads will see the updated value rather than 
//relying on a potentially stale cached value.
public class VolatileExample {

	static volatile boolean running = true;
	
	public static void main(String[] args) throws InterruptedException{
		
		Thread t1 = new Thread( () -> {
			while(running) {
				// Employee processing
			}
			System.out.println("Processing stopped");
		});
		t1.start();
		Thread.sleep(1000);
		running = false;
		System.out.println("Stop signal sent");
	}

}
// volatile does not make counter++ thread-safe. This still cause race condition because incrementing involves
// reading, modifying and writing.
//For counters, use AtomicInteger or synchronized