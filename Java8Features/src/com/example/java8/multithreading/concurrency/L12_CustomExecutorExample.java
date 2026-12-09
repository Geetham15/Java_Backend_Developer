package com.example.java8.multithreading.concurrency;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class L12_CustomExecutorExample {

	public static void main(String[] args) {
		
		ExecutorService executor = Executors.newFixedThreadPool(2);
		try {
			CompletableFuture<String> employee1 =
                    CompletableFuture.supplyAsync(
                            () -> "David - IT", executor); //tells completableFuture to execute task using custom thread pool
										// instead of common ForkJoinPool
            CompletableFuture<String> employee2 =
                    CompletableFuture.supplyAsync(
                            () -> "John - HR", executor);

            CompletableFuture<String> employee3 =
                    CompletableFuture.supplyAsync(
                            () -> "Mary - Finance", executor);

            // Wait for all three tasks to complete
            CompletableFuture<Void> allTasks =
            CompletableFuture.allOf(
                    employee1, employee2, employee3);
            
            //handle exception
            allTasks.exceptionally(ex->{
            	System.out.println("Error generating employee reports:"
            			+ex.getMessage());
            	return null;
            }).join();

            // Collect and print results
            System.out.println(employee1.join());
            System.out.println(employee2.join());
            System.out.println(employee3.join());

			
		}finally {
			// Always shut down the executor
			//Stops accepting new tasks but allows already-submitted tasks to finish
			executor.shutdown();
			System.out.println("Executor service shut down.");
		}
	}

}
