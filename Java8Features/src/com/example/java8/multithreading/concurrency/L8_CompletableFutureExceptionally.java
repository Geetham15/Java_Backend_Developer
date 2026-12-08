package com.example.java8.multithreading.concurrency;

import java.util.concurrent.CompletableFuture;


public class L8_CompletableFutureExceptionally{

	public static void main(String[] args){

		//exceptionally() - handles exception and provides a fallback result
		CompletableFuture<Double> future = 
				CompletableFuture.supplyAsync(() -> {
					double monthlySalary = -1.0;//75000.0;
					
					if(monthlySalary <0) {
						throw new RuntimeException("Invalid salary");
					}
					return monthlySalary * 12;
				}).exceptionally(ex -> {
					System.out.println("Error : " + ex.getMessage());
					return 0.0;
				});
		System.out.println("Annual Salary in exceptionally: " + future.join());
		
		//handle() - executes whether the previous operation succeeds or fails
		CompletableFuture<Double> handleFuture = 
				CompletableFuture.supplyAsync(() -> 75000.0)
				.handle((salary,ex) -> {
					
					if(ex!=null) {
						System.out.println("Error occured");
						return 0.0;
					}
					return salary * 12;
				});
		System.out.println("Annual salary in handle : " + handleFuture.join());

	}

}
