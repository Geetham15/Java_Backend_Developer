package com.example.java8.multithreading.basics;
//6 thread states through the Thread.State enum
/*
 * NEW   			Thread object created, but not started
 * RUNNABLE 		Ready to run or currently running
 * BLOCKED			Waiting to acquire a monitor lock
 * WAITING			Waiting indefinitely for another thread's action
 * TIMED_WAITING	Waiting for specified time
 * TERMINATED 		Thread execution completed
 */
public class ThreadLifeCycleExample {

	public static void main(String[] args) throws InterruptedException {

		Thread t1 = new Thread(() -> {
			System.out.println("Thread is running");
			try {
				Thread.sleep(2000);
			} catch (InterruptedException ex) {
				Thread.currentThread().interrupt();
			}

			System.out.println("Thread execution completed");
		});
		// State 1: NEW
		System.out.println(t1.getState());
		// Start thread
		t1.start();
		// State may be RUNNABLE or TIMED_WAITING
		Thread.sleep(500);
		System.out.println(t1.getState());
		// Wait for thread to finish
		t1.join();

		// State 6: TERMINATED
		System.out.println(t1.getState());
	}

}

/*
 * 	NEW
	Thread is running
	TIMED_WAITING
	Thread execution completed
	TERMINATED
*/

/*
 * sleep() - Pauses the current thread for a specified time
 * join() - Makes the calling thread wait for another thread to finish
 * interrupt() - Requests interruption of a thread
 * sleep() does not release locks that the thread holds.
 * Waiting to acquire a synchronized lock → BLOCKED
 */
