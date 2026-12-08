package com.example.java8.multithreading.concurrency;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class L4_FutureMethodsExample {

	public static void main(String[] args) throws Exception {

		ExecutorService executor = Executors.newFixedThreadPool(2);
		
		try {
			Callable<String> task = () -> {
				Thread.sleep(3000);
				return "Employee Report generated";
			};

			Future<String> future = executor.submit(task);

			System.out.println("Is task completed? " + future.isDone());

			try {
				String result = future.get(2, TimeUnit.SECONDS); // task takes 5 seconds, but we wait only for 2 seconds
				System.out.println(result);
			} catch (TimeoutException ex) {
				System.out.println("Task is taking longer than expected!");
			}
			System.out.println("Is task completed? " + future.isDone());
		} finally {
			executor.shutdown(); // allows submitted task to finish
		}
	}

}

//future.cancel(true) - attempts to cancel the task. The true argument requests interruption if the task is already running
//Cancellation is not guaranteed to stop a task that doesn't respond to interruption.