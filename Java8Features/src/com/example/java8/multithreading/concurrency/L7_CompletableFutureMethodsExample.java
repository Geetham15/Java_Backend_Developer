package com.example.java8.multithreading.concurrency;

import java.util.concurrent.CompletableFuture;

public class L7_CompletableFutureMethodsExample {

	public static void main(String[] args) {
		
		//thenApply() - transforms one result into another result
		CompletableFuture<Double> future = 
				CompletableFuture.supplyAsync( () -> {
					double monthlySalary = 90000.0;
					return monthlySalary * 12;
				})
			.thenApply(annualSalary -> annualSalary * 1.10);
			System.out.println("Annual salary with bonus: " + future.join());
		
			
		//thenAccept() - consume the result but does not return a value
		CompletableFuture<Void> consumeFuture = 
				CompletableFuture.supplyAsync(() -> {
					double monthlySalary = 90000.0;
					return monthlySalary * 12;
				})
				.thenAccept(annualSalary -> {
					System.out.println("Annual Salary: " + annualSalary);
				});

		//thenCombine() - combines two results		
		CompletableFuture<Double> salaryFuture = 
					CompletableFuture.supplyAsync( () -> 91000.0);
		CompletableFuture<Double> bonusFuture = 
				CompletableFuture.supplyAsync( () -> 10000.0);
		
		CompletableFuture<Double> totalSalaryFuture = 
				salaryFuture.thenCombine(
						bonusFuture,
						(salary, bonus) -> salary + bonus);
		System.out.println("Total compensation: " + totalSalaryFuture.join());

		CompletableFuture<Double> cfuture =
			    CompletableFuture.supplyAsync(() -> 75000.0)
			        .thenApply(salary -> salary * 1.10)			       
			        .thenApply(salary -> salary + 5000);
		 			System.out.println("Salary increment " + cfuture.join());
			        System.out.println("Salary bonus " + cfuture.join());
	}

}
