package com.example.java8.multithreading.concurrency.utilities;

import java.util.concurrent.ConcurrentHashMap;
/*Create a class named P5_ConcurrentHashMapExample.
	1. Create a ConcurrentHashMap<Integer, Integer>.
	2. Store employee ID as the key and processing count as the value.
	3. Create two threads.
	4. Each thread increments the processing count for employee ID 101 1,000 times.
	5. Use merge() with Integer::sum.
	6. Start both threads and use join().
	7. Print the final count.
*/
public class P5_ConcurrentHashMapExample {

	public static void main(String[] args) throws InterruptedException {
		
		ConcurrentHashMap<Integer, Integer> employeeCounts = new ConcurrentHashMap<>();
				
		Runnable task = ()->{
			for(int i=0;i<1000;i++) {
				//This operation atomically adds 1 to the existing count, or inserts 1 if the key doesn't exist.
				employeeCounts.merge(101, 1, Integer::sum);
			}
		};
		Thread t1 = new Thread(task);
		Thread t2 = new Thread(task);
		
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		
		System.out.println(
                "Employee 101 processing count: "
                + employeeCounts.get(101));
	}

}
/*
	ConcurrentHashMap.merge() performs the update atomically for that key.
	 
	This makes it very useful for:
	- Concurrent employee processing.
	- Counting API requests.
	- Tracking background jobs.
	- Maintaining application statistics.
*/