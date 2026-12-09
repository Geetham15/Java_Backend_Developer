package com.example.java8.multithreading.concurrency.utilities;

import java.util.concurrent.locks.ReentrantLock;

/*
 * ReentrantLock is a class in java.util.concurrent.locks that allows only one thread at a time 
 * to execute a protected section of code.
   It provides functionality similar to synchronized, but gives us more control over locking and unlocking.
 */
public class L4_ReentrantLockExample {

	static int counter = 0;
	
	static ReentrantLock lock = new ReentrantLock();
	
	public static void increment() {
		//If Thread 1  holds the lock, thread2 wait until thread1 releases it.
		lock.lock();
		try {
			counter++;
		}finally {
			lock.unlock();
		}
		
		//tryLock
		//If Thread 1 holds the lock and Thread 2 calls lock.tryLock(),
		//Thread 2 immediately gets false and can continue other work.
		/*
		if (lock.tryLock()) {
		    try {
		        System.out.println("Lock acquired");
		    } finally {
		        lock.unlock();
		    }
		} else {
		    System.out.println("Could not acquire lock. Doing other work.");
		}*/
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		Runnable task = () -> {
			for(int i=1;i<=1000;i++) {
				increment();
			}
		};
		
		Thread t1 = new Thread(task);
		Thread t2 = new Thread(task);
		
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		
		System.out.println("Counter : " + counter);
	}

}
/*
	What does reentrant mean?
	
	A thread that already holds a lock can acquire the same lock again without blocking itself.
	For example, if Thread 1 acquires a ReentrantLock twice, it must unlock it twice before another 
	thread can acquire it.
*/