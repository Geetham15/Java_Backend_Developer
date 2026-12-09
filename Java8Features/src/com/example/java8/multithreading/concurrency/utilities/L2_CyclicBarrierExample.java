package com.example.java8.multithreading.concurrency.utilities;

import java.util.concurrent.CyclicBarrier;

/*
 * CyclicBarrier is a Java concurrency utility that allows a group of threads to wait for each other until 
 * 	all threads reach a common point (barrier).
	Once all threads reach the barrier, they are released and continue execution.
	
	Think about your Employee Management System.
	
	Suppose three services independently collect employee information:
	1. Employee Service
	2. Department Service
	3. Salary Service
	All three services must finish collecting their information before the final report can be generated.
 */
public class L2_CyclicBarrierExample {

	public static void main(String[] args) {
		
		CyclicBarrier barrier = new CyclicBarrier(3);

		Runnable task = () -> {

            try {

                System.out.println(
                        Thread.currentThread().getName()
                        + " collecting data...");

                Thread.sleep(2000);

                System.out.println(
                        Thread.currentThread().getName()
                        + " reached the barrier.");

                barrier.await(); //Wait until all parties reach the barrier

                System.out.println(
                        Thread.currentThread().getName()
                        + " generating report...");

            } catch (Exception e) {
                e.printStackTrace();
            }
        };
        
        new Thread(task, "Employee Service").start();
        new Thread(task, "Department Service").start();
        new Thread(task, "Salary Service").start();
        
	}

}
/*
CountDownLatch: One thread waits for other operations to finish.
CyclicBarrier: A group of threads waits for each other.
*/