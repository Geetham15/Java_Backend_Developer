package com.example.java8.multithreading.concurrency.utilities;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class P2_EmployeeCyclicBarrierExample {

	public static void main(String[] args) {

		CyclicBarrier barrier = new CyclicBarrier(3, () -> {
			System.out.println("All employee data collected!");
		});

		Runnable task = () -> {
			try {
				System.out.println(Thread.currentThread().getName() + " collecting data....");

				Thread.sleep(2000);

				System.out.println(Thread.currentThread().getName() + " reached barrier ....");

				barrier.await(5, TimeUnit.SECONDS);

				System.out.println(Thread.currentThread().getName() + " generating reports");

			} catch (InterruptedException e) {

				System.out.println("Thread interrupted.");
				Thread.currentThread().interrupt();

			} catch (BrokenBarrierException e) {

				System.out.println("Barrier is broken.");

			} catch (TimeoutException e) {

				System.out.println("Barrier timed out.");
			} catch (Exception e) {
				e.printStackTrace();
			}
		};

		new Thread(task, "Employee Service").start();
		new Thread(task, "Department Service").start();
		new Thread(task, "Salary Service").start();
	}

}
