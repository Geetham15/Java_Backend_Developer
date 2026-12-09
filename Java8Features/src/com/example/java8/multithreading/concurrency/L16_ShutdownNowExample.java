package com.example.java8.multithreading.concurrency;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
 * shutdownNow() attempts to stop all actively executing tasks.

	It:
	- Stops accepting new tasks.
	- Attempts to interrupt running tasks.
	- Returns tasks that were submitted but never started.
	- Does not guarantee that running tasks will stop immediately.
 */
public class L16_ShutdownNowExample {

	public static void main(String[] args) {
		
		ExecutorService executor = Executors.newFixedThreadPool(2);

		for (int i = 1; i <= 5; i++) {

			int taskId = i;

			executor.submit(() -> {

				try {
					System.out.println("Executing task: " + taskId);

					Thread.sleep(5000);

				} catch (InterruptedException e) {

					System.out.println("Task interrupted: " + taskId);

					Thread.currentThread().interrupt();
				}
			});
		}

		List<Runnable> pendingTasks = executor.shutdownNow();

		System.out.println("Pending tasks: " + pendingTasks.size());
	}

}
/*
 * Since the pool has two threads and five tasks are submitted, some tasks may be waiting in the queue 
 * 	when shutdownNow() is called.
	Those tasks that never started are returned in pendingTasks.
	The exact output can vary depending on thread scheduling.
	
	
	Difference between shutdown() and shutdownNow()
	
	Feature							shutdown()				shutdownNow()
	Accepts new tasks				No						No
	Running tasks					Allowed to finish		Attempts to interrupt
	Queued tasks					Execute normally		Returned without execution
	Immediate termination			No						Attempts to stop immediately
	Guarantees running tasks stop	No						No
	
	When should we use each method?
	Use shutdown() when:
	- Your application is shutting down normally.
	- You want submitted employee reports to finish.
	- You don't want to lose queued background jobs.
	Use shutdownNow() when:
	- You need to attempt an urgent shutdown.
	- Pending tasks should not execute.
	- Running tasks should be asked to stop.

	In production, you can also use awaitTermination() to wait for the executor to terminate, and 
	call shutdownNow() if it doesn't terminate within your chosen timeout.

*/
