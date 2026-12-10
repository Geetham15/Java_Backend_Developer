package com.example.java8.multithreading.concurrency.utilities;

import java.util.concurrent.locks.ReentrantReadWriteLock;
/*
 * Java provides ReentrantReadWriteLock, which has two locks:
	Lock				Behaviour
	Read lock		Multiple threads can read simultaneously.
	Write lock		Only one thread can write; it excludes readers and other writers.
	
	Important rules
	- Multiple readers can hold the read lock simultaneously.
	- A writer must wait until existing readers release their read locks.
	- Readers must wait while a writer holds the write lock.
	- Only one writer can hold the write lock at a time.
 */
public class L5_ReadWriteLockExample {

	//2 read thread and 1 write thread
	
	static double salary = 50000;
	
	static ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
	
	public static void readSalary() {
		
		lock.readLock().lock();
		try {
			System.out.println(Thread.currentThread().getName() + " reading salary : " + salary);
		}finally {
			lock.readLock().unlock();
		}
	}
	
public static void updateSalary() {
		
		lock.writeLock().lock();
		try {
			salary+=500;
			System.out.println(Thread.currentThread().getName() + " updating salary : " + salary);
		}finally {
			lock.writeLock().unlock();
		}
	}

	public static void main(String[] args) throws InterruptedException {
		
		Thread t1 = new Thread(
	            () -> readSalary(), "Reader-1");

	        Thread t2 = new Thread(
	            () -> readSalary(), "Reader-2");

	        Thread t3 = new Thread(
	            () -> updateSalary(), "Writer-1");

	        t1.start();
	        t2.start();
	        t3.start();

	        t1.join();
	        t2.join();
	        t3.join();

	        System.out.println("Final Salary: " + salary);
		

	}

}
