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

	public static void main(String[] args) {
		
		Runnable task = () -> {
			
			try {
				readSalary();
				updateSalary();
			}catch(Exception ex) {
				Thread.currentThread().interrupt();
			}
		};
		
		Thread t1 = new Thread(task);
		Thread t2 = new Thread(task);
		
		t1.start();
		t2.start();
		

	}

}
