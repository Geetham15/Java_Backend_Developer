package com.example.java8.multithreading.concurrency;

import java.util.concurrent.CompletableFuture;

public class P1_ThenComposeEmployeeExample {

	public static CompletableFuture<String> getEmployee(int employeeId) {

		return CompletableFuture.supplyAsync(() -> {
			return "Employee ID: " + employeeId;
		});
	}

	public static CompletableFuture<Double> getSalary(int employeeId) {

		return CompletableFuture.supplyAsync(() -> {
			if (employeeId == 101) {
				return 75000.0;
			} else {
				return 60000.0;
			}
		});

	}

	public static void main(String[] args) {

		CompletableFuture<String> future = getEmployee(101)
				.thenCompose(employee -> getSalary(101)
						.thenApply(salary -> employee + ", Salary: " + salary)
				);

		System.out.println(future.join());
	}

}

/*
	Difference between thenCombine() and thenCompose()
	--------------------------------------------------
	Feature		thenCombine()						thenCompose()
	Purpose		Combines two independent results	Chains dependent operations
	Input		Two CompletableFutures				Result from previous operation
	Execution	Both tasks can run independently	Next task depends on previous result
	Output		Combined result						Flattened CompletableFuture
	
	Interview shortcut:
	- Independent tasks → thenCombine()
	- Dependent tasks → thenCompose()
*/