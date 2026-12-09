package com.example.java8.multithreading.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*shutdown() tells the ExecutorService to stop accepting new tasks
	However:
	- Already submitted tasks are allowed to complete.
	- Tasks waiting in the queue are also allowed to execute.
	- Running tasks are not interrupted.
	- The executor eventually terminates after all submitted tasks finish.
*/
public class L15_ShutdownExample {

	public static void main(String[] args) {

		ExecutorService executor = Executors.newFixedThreadPool(2);

		for (int i = 1; i <= 5; i++) {
			int taskId = i;
			executor.submit(() -> {
				System.out.println("Executing task: " + taskId);
			});
		}

		executor.shutdown();

		System.out.println("Shutdown initiated");

	}

}
//Here, five tasks are submitted to a pool of two threads.
//Even after calling shutdown(), all five submitted tasks are allowed to complete.
