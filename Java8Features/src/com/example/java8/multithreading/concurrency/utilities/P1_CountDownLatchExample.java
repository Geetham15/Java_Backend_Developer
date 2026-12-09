package com.example.java8.multithreading.concurrency.utilities;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/*
 * Create a CountDownLatch with count 3.
	Start three threads:
	- Employee Service
	- Department Service
	- Salary Service
	Each thread should sleep for 2 seconds and then call countDown().
	The main thread should wait using await().
	Print "All services completed. Generating report..." after all three finish.
 */
public class P1_CountDownLatchExample {

	public static void main(String[] args) throws InterruptedException {

		CountDownLatch latch = new CountDownLatch(3);

		Runnable task = () -> {
			try {
				Thread.sleep(2000);
				System.out.println(Thread.currentThread().getName() + " completed");
			} catch (InterruptedException ex) {
				Thread.currentThread().interrupt();
			} finally {
				latch.countDown();
			}
		};

		new Thread(task, "Employee Service").start();
		new Thread(task, "Department Service").start();
		new Thread(task, "Salary Service").start();

		System.out.println("Waiting for all services...");

		boolean completed = latch.await(2, TimeUnit.SECONDS);

		if (completed) {
			System.out.println("All services are completed");
			System.out.println("Generating employee report...");
		} else {
			System.out.println("Timeout! Not all services completed");
		}
	}

}
