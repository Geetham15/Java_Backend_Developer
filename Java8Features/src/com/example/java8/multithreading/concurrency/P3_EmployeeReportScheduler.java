package com.example.java8.multithreading.concurrency;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
/*
 * Requirements
	1. Create a ScheduledExecutorService with 2 threads.
	2. Schedule an employee report task using scheduleAtFixedRate().
	3. Set the initial delay to 2 seconds.
	4. Set the period to 5 seconds.
	5. Print this message each time the task executes:
 */
public class P3_EmployeeReportScheduler {

	public static AtomicInteger counter = new AtomicInteger(0);
	public static void main(String[] args) {


		ScheduledExecutorService scheduler =
				Executors.newScheduledThreadPool(2);
		
			scheduler.scheduleAtFixedRate(() -> {
				System.out.println("Generating employee reports....");
				
				int count = counter.incrementAndGet();
				System.out.println("Execution count: " + count);
				
				if(count == 4) {
					System.out.println("Four reports generated. Shutting down...");
					scheduler.shutdown();
				}
				
			}, 2, 5, TimeUnit.SECONDS);
		 
		}
	}

