package com.example.java8.multithreading.concurrency;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class L3_EmployeeSalaryCallableExample {

	public static void main(String[] args) throws Exception {

		ExecutorService executor = Executors.newFixedThreadPool(2);

		Callable<Double> task = () -> {
			// Thread.sleep(3000);
			System.out.println("Calculating salary using: " + Thread.currentThread().getName());
			double monthlySalary = 7500;
			return monthlySalary * 12;
		};
		try {
			Future<Double> future = executor.submit(task);

			System.out.println("Waiting for result...");

			Double annualSalary = future.get(); // retrieves result. get() blocks the calling thread until the result is
												// available

			System.out.println("Annual Salary : " + annualSalary);
		} finally {
			executor.shutdown();
		}
	}

}

/*
 * Runnable vs Callable – summary Feature Runnable Callable Method run() call()
 * Return value No Yes Checked exceptions No direct checked exception
 * declaration Yes Executor method execute() or submit() submit() Result
 * handling No task result Future
 * 
 * One more important distinction: submit(Runnable) also returns a Future<?>,
 * but its result is null when the task completes normally.
 */