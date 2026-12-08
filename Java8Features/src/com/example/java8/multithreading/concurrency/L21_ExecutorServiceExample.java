package com.example.java8.multithreading.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class L21_ExecutorServiceExample {

	public static void main(String[] args) {
		
		// Create a thread pool with 2 worker threads
		ExecutorService executor = Executors.newFixedThreadPool(2); 
		//A fixed thread pool reuses a limited number of worker threads to execute multiple tasks. 
		//It reduces the overhead of creating new threads repeatedly and makes thread resource management easier.
		
		// Create a task
		Runnable task = () -> {
			for(int i=0; i<5;i++) {
				System.out.println(i +" : "+ Thread.currentThread().getName());
			}
		};
		
		 // Submit the same task 4 times
		executor.execute(task);
		executor.execute(task);
		executor.execute(task);
		executor.execute(task);
		/*
		 * With two worker threads and four submitted tasks:
			- Two tasks can execute concurrently.
			- The other two tasks wait in the executor's work queue.
			- When a worker finishes, it picks up another waiting task.
		 */
		
		// Stop accepting new tasks
		executor.shutdown(); //Allows already submitted tasks to finish.
							 //Does not immediately terminate running threads.




	}

}
