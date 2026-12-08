package com.example.java8.multithreading.concurrency;

import java.util.concurrent.CompletableFuture;


public class L9_ThenComposeExample {

	public static void main(String[] args) {
		
		//thenCompose() - flattens the nested CompletableFuture<String> into one CompletableFuture
		CompletableFuture<String> employeeFuture = 
				CompletableFuture.supplyAsync( () -> {
					System.out.println("Fetching employee details .....");
					return "Employee ID: 101";
				}).thenCompose(employee -> 
					CompletableFuture.supplyAsync(()->{
						System.out.println("Fetching salary details .....");
						return employee + ", Annual Salary: 90000";
					})
				
				);
		System.out.println(employeeFuture.join());
		
		//thenApply() - returns the nested CompletableFuture
		CompletableFuture<CompletableFuture<String>> future =
			    CompletableFuture.supplyAsync(() -> "Geetha")
			        .thenApply(name ->
			            CompletableFuture.supplyAsync(() -> "Hello " + name)
			        );
		
	}

}
//thenCompose()	- Chains dependent asynchronous operations and flattens the result