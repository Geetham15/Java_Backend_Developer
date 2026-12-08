package com.example.java8.multithreading.concurrency;

import java.util.concurrent.CompletableFuture;

public class L6_CompletableFutureEmployeeSalaryReturnExample {

	public static void main(String[] args) {
		
		
		CompletableFuture<Double> future =
				CompletableFuture.supplyAsync( () -> {
					
					double monthlySalary = 75000;
					return monthlySalary * 12;
				});
		
		Double annualSalary = future.join();
		System.out.println("Annual Salary : " + annualSalary);

	}

}
/*
Method			Purpose												Return value
runAsync()		Executes a task without returning a result		CompletableFuture<Void>
supplyAsync()	Executes a task and returns a result			CompletableFuture<T>
*/