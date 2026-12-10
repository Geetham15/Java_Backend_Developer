package com.example.java8.multithreading.concurrency.utilities;

import java.util.concurrent.locks.ReentrantLock;

/*
 * Requirements:
	1. Create a shared double salary = 50000.
	2. Create a ReentrantLock.
	3. Write an updateSalary() method.
	4. Acquire the lock before updating salary.
	5. Increase salary by 5000.
	6. Release the lock inside finally.
	7. Create two threads that each call updateSalary().
 */
public class P3_EmployeeSalaryUpdateExample {

	static double salary = 50000;
	
	static ReentrantLock lock = new ReentrantLock();

	public static void updateSalary() {
		lock.lock();
		try {
			salary += 5000;
			System.out.println("Employee Salary: " + salary);
		} finally {
			lock.unlock();
		}
	}

	public static void main(String[] args) throws InterruptedException {

		Runnable task = () -> {
			updateSalary();
		};
		
		Thread t1 = new Thread(task);
		Thread t2 = new Thread(task);
		
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		
		 System.out.println("Final Salary: " + salary);
	}

}
