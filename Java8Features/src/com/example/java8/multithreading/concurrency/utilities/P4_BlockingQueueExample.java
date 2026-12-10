package com.example.java8.multithreading.concurrency.utilities;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
/*
 * What is BlockingQueue?
	A BlockingQueue is a thread-safe queue that allows one thread to add items while another thread retrieves them.
	
	It automatically handles waiting:
	- If the queue is full, the producer waits when using put().
	- If the queue is empty, the consumer waits when using take().
	This is called the Producer-Consumer pattern.
	
	Real-world example
	Imagine an Employee Management System:
	- Producer thread retrieves employee records and puts them into a queue.
	- Consumer thread takes employee records from the queue and processes them.
	
	Creating a BlockingQueue
	Java provides several implementations:
	Implementation			Behaviour
	ArrayBlockingQueue		Fixed capacity
	LinkedBlockingQueue		Optionally bounded
	PriorityBlockingQueue	Elements processed by priority
	SynchronousQueue		Direct handoff; no storage
	
	Important methods
	Method	Behaviour
	put()	Adds an element; waits if full
	take()	Retrieves an element; waits if empty
	offer()	Attempts to add without waiting indefinitely
	poll()	Attempts to retrieve without waiting indefinitely
 */
/*
 * Requirements:
	1. Create an ArrayBlockingQueue with capacity 2.
	2. Producer adds five employee names: David, John, Mary, Peter, and Sarah.
	3. Consumer retrieves all five employee names.
	4. Print:
	   - Produced: EmployeeName
	   - Consumed: EmployeeName
	5. Use put() and take().
	6. Use join() in the main method to wait for both threads.
	Hint: Use a loop that runs five times in both producer and consumer.
 */
/*
 * BlockingQueue is thread-safe and provides automatic blocking when full or empty.
 */
public class P4_BlockingQueueExample {

	static BlockingQueue<String> queue = new ArrayBlockingQueue<>(2);

	public static void main(String[] args) throws InterruptedException {

		Runnable producer = () -> {
			try {
				String[] employees = { "David", "John", "Mary", "Peter", "Sarah" };

				for (String employee : employees) {
					queue.put(employee);
					System.out.println("Produced: " + employee);
				}
			} catch (InterruptedException ex) {
				Thread.currentThread().interrupt();
			}
		};

		Runnable consumer = () -> {
			try {
				for (int i = 0; i < 5; i++) {
					String employee = (String) queue.take();
					System.out.println("Consumed: " + employee);

					Thread.sleep(1000);
				}
			} catch (InterruptedException ex) {
				Thread.currentThread().interrupt();
			}
		};
		
		Thread producerThread = new Thread(producer);
		Thread consumerThread = new Thread(consumer);

		producerThread.start();
		consumerThread.start();
		
		producerThread.join();
		consumerThread.join();

		System.out.println("All employees processed.");
	}

}
