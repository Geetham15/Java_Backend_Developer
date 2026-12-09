package com.example.java8.multithreading.concurrency;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/*
 * It allow us to execute tasks:
 * - After a specified delay.
 * - Repeatedly at fixed intervals.
 * - Repeatedly with a delay between executions.
 */
public class L13_ScheduledExecutorServiceExample {

	public static void main(String[] args) {
		
		ScheduledExecutorService scheduler =
				Executors.newScheduledThreadPool(2);

		try {
			
			System.out.println("Request received.....");
			
			scheduler.schedule(() -> {
				System.out.println("Employee report generated!");
			}, 5, TimeUnit.SECONDS);
			
			System.out.println("Main thread continues...");
		}finally {
			scheduler.shutdown();
		}
	}

}

//Report is generated after 5 seconds, while main thread continues executing.
//schedule() executes a task only once after the delay
