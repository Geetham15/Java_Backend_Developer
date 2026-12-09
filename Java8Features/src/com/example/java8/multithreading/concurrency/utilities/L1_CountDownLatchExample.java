package com.example.java8.multithreading.concurrency.utilities;

import java.util.concurrent.CountDownLatch;

/*
 * CountDownLatch is a synchronization utility that allows one or more threads to wait until a specified number of operations are completed.

	Think of an employee report that depends on three independent services:
	- Employee service
	- Department service
	- Salary service
	We want to generate the final report only after all three services finish.
 */
public class L1_CountDownLatchExample {

	public static void main(String[] args) throws InterruptedException {
		
		CountDownLatch latch = new CountDownLatch(3); //Initialize count to 3
		
		Runnable task = () -> {
			System.out.println(Thread.currentThread().getName() + " completed");
			latch.countDown(); //Decrement count by 1
		};
		
		new Thread(task, "Employee Service").start();
		new Thread(task, "Department service").start();
		new Thread(task, "Salary Service").start();
		
		System.out.println("Waiting for all services....");
		
		latch.await(); // Wait until count becomes zero
		System.out.println("Current count: " + latch.getCount()); // Get current count
		
		// once the count becomes zero, waiting threads are released.
		// This is one-time- use utility. Once count is zero, it cannot be reset
		System.out.println("All services completed!");
		System.out.println("Generating employee report....");

	}

}
