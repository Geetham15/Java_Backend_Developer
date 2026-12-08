package com.example.java8.multithreading.concurrency;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class L3_EmployeeSalaryCallableExample {

	public static void main(String[] args) throws Exception{

		ExecutorService executor = Executors.newFixedThreadPool(2);
		
		Callable<Double> task = () -> {
			System.out.println("Calculating salary using: " +
						Thread.currentThread().getName());
			double monthlySalary = 6000;
			return monthlySalary * 12;
		};
		
		Future<Double> future = executor.submit(task);
		
		Double annualSalary = future.get();
		
		System.out.println("Annual Salary : " + annualSalary);
		
		executor.shutdown();
	}

}
