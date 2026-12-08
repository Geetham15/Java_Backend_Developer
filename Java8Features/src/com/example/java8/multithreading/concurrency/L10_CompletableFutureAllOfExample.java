package com.example.java8.multithreading.concurrency;

import java.util.List;
import java.util.concurrent.CompletableFuture;

//waits for all task to complete
//collect all results into a List<String>
public class L10_CompletableFutureAllOfExample {

	public static void main(String[] args) {
		
		CompletableFuture<String> employee1 = 
				CompletableFuture.supplyAsync(() -> "Report 101");
		CompletableFuture<String> employee2 = 
				CompletableFuture.supplyAsync(() -> "Report 102");
		CompletableFuture<String> employee3 = 
				CompletableFuture.supplyAsync(() -> "Report 103");
		
		//waits for all three future to complete
		CompletableFuture<Void> allTasks =
				CompletableFuture.allOf(employee1, employee2, employee3);
		
		List<String> reports = allTasks.thenApply(result ->
				List.of(
						employee1.join(),
						employee2.join(),
						employee3.join()
						)
				).join();
		
		reports.forEach(System.out::println);

	}

}
//thread-safe -  allTask have completed successfully before we call the individual join() methods. 
//These results are already available
