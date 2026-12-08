package com.example.java8.multithreading.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
 * ExecutorService extends the Executor interface
 * It provides additional functionality:
 * 	- Submit task
 * 	- Manage Thread pools
 *  - Obtain results from tasks.
 *  - Shutdown execution services
 *  - Manage asynchronous execution
 *  
 *  Some important methods:
		Method					Purpose
		execute()			Executes a Runnable task
		submit()			Submits a task and returns a Future
		shutdown()			Stops accepting new tasks
		shutdownNow()		Attempts to stop running tasks
		isShutdown()		Checks whether shutdown has started
		isTerminated()		Checks whether all tasks have completed
 */
public class L2_ExecutorServiceExample {

	public static void main(String[] args) {
		

		ExecutorService executor = Executors.newFixedThreadPool(3); //3 worker threads
		
		Runnable task = () -> {
			System.out.println("Processing employee report using: "
						+ Thread.currentThread().getName());
		};
		
		executor.execute(task);
		executor.execute(task);
		executor.execute(task);
		executor.execute(task);
		executor.execute(task);
		
		executor.shutdown();
	}

}
