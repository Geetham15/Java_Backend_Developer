package com.example.java8.multithreading.concurrency;

import java.util.concurrent.CompletableFuture;

/*
 * CompletableFuture is a java class used for asynchronous programming
 * It allows us to:
 * 	- Execute tasks asynchronously.
 *  - Retrieves results without immediately blocking.
 *  - Combine results from multiple tasks.
 *  - Handle exceptions
 *  - Performs additional operations when a task completes.
 *  
 *  It implements Future and CompletionStage interfaces.
 */
public class L5_CompletableFutureExample {

	public static void main(String[] args) {
		
		//Executes tasks asynchronously. It does not return a result, so its type is CompletableFuture<Void>
		CompletableFuture<Void> future = 
				CompletableFuture.runAsync(() -> {
					System.out.println(
							"Processing employee using : "
							+Thread.currentThread().getName());
				}); //runAsync() uses common FortJoinPool by default unless you supply your own executor.
		
		//waits until asynchronous task completes
		future.join();
		System.out.println("Main thread completed");
	}

}
