package com.example.java8.multithreading.concurrency;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class P2_EmployeeReportAllOfExample {

	public static void main(String[] args) {
		
		CompletableFuture<String> employee1 = 
				CompletableFuture.supplyAsync(() -> "David - IT");
		
		CompletableFuture<String> employee2 = 
				CompletableFuture.supplyAsync(() -> "John - HR");
		
		CompletableFuture<String> employee3 = 
				CompletableFuture.supplyAsync(() -> "Mary - Finance");
		
		CompletableFuture<Void> allTasks = 
				CompletableFuture.allOf(employee1, employee2, employee3);
		
		List<String> results = allTasks.thenApply(result ->
			List.of(employee1.join(),
					employee2.join(),
					employee3.join())
				).join();
		
		results.forEach(System.out::println);

	}

}
