package com.example.java8.multithreading.concurrency.utilities;

import java.util.concurrent.Semaphore;

/*
 * A Semaphore controls how many threads can access a shared resource at the same time.

	Think about your Employee Management application.
	
	Suppose:
	- Your application has 10 employee-processing threads.
	- An external employee verification service allows only 3 concurrent requests.
	- We must prevent more than 3 threads from accessing that service simultaneously.
	We can use Semaphore to control access.
 */
public class L3_SemaphoreExample {

	public static void main(String[] args) {
		//non-fair mode
		Semaphore semaphore = new Semaphore(2); // allows 2 concurrent permit holders
		
		//fair mode
		//Semaphore semaphore = new Semaphore(2,true);
		

		Runnable task = () -> {
			boolean acquired = false;
			try {
				semaphore.acquire(); //acquires a permit
				acquired = true;

				System.out.println(Thread.currentThread().getName() + " is verifying employee....");

				Thread.sleep(3000);

				System.out.println(Thread.currentThread().getName() + " verification completed.");

			} catch (InterruptedException ex) {
				Thread.currentThread().interrupt();
			} finally {
				if (acquired) {
					semaphore.release();// We release the permit in finally so that it is returned even 
										// if an exception occurs while processing.
				}
			}
		};

		for (int i = 1; i <= 5; i++) {
			new Thread(task, "Employee " + i).start(); // 5 threads started
		}
	}

}
