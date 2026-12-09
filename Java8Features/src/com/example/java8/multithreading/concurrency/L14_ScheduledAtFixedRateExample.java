package com.example.java8.multithreading.concurrency;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

// Executes at fixed intervals
public class L14_ScheduledAtFixedRateExample {

	public static void main(String[] args) {
		
		ScheduledExecutorService scheduler = 
				Executors.newScheduledThreadPool(2);
		
		/*
		This task continues running until the scheduler is shut down or the scheduled task is cancelled.
		For this demonstration, the application keeps running because we haven't shut down the scheduler.
		*/
		
		//scheduleAtFixedRate(task, initialDelay, period, timeUnit);
		scheduler.scheduleAtFixedRate(()->{
			System.out.println("Checking employee records: " +
						System.currentTimeMillis());
		}, 2, 5, TimeUnit.SECONDS);
		
		//Waits for the previous execution to finish, then waits for the specified delay
		//the next execution starts approximately 8 seconds after the previous execution started.
		/*
		 * 	Initial delay: 2 seconds.
			Task execution time: approximately 3 seconds.
			Delay after completion: 5 seconds.
		 */
		scheduler.scheduleWithFixedDelay(
		        () -> {
		            System.out.println("Generating employee report...");
		            try {
		                Thread.sleep(3000);
		            } catch (InterruptedException e) {
		                Thread.currentThread().interrupt();
		            }
		        },
		        2,
		        5,
		        TimeUnit.SECONDS
		);
		

	}

}
/*
 * Method					Behaviour
schedule()					Executes once after a delay
scheduleAtFixedRate()		Repeats according to a fixed schedule
scheduleWithFixedDelay()	Waits for the previous execution to finish, then waits for the specified delay
*/
