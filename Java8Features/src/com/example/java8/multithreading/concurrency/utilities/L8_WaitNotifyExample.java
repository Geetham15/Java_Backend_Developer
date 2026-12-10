package com.example.java8.multithreading.concurrency.utilities;

// wait(), notify(), notifyAll() methods are part of Java's Object class and are used for 
// communication between threads.
/*
	Method		Purpose
	wait()		Makes the current thread wait and releases the object's monitor.
	notify()	Wakes up one thread waiting on the same object's monitor.
	notifyAll()	Wakes up all threads waiting on the same object's monitor.
 */
public class L8_WaitNotifyExample {

	static final Object lock = new Object();

	public static void main(String[] args) {

		Thread consumer = new Thread(() -> {
			synchronized (lock) {
				try {
					System.out.println("Consumer waiting .....");
					lock.wait(); // Makes the current thread wait and releases the object's monitor

					System.out.println("Consumer resumed!");
				} catch (InterruptedException ex) {
					Thread.currentThread().interrupt();
				}
			}
		});

		Thread producer = new Thread(() -> {
			synchronized (lock) {
				System.out.println("Producer notifying.....");
				lock.notify(); // Wakes up one thread waiting on the same object's monitor
			}
		});

		consumer.start();
		
		try {
			Thread.sleep(1000); // doesnot release the monitor
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		producer.start();

	}

}
/* output
 	Consumer waiting...
	Producer notifying...
	Consumer resumed!
*/

/*
 
 Let's understand exactly what happens.
1. Thread 1 enters synchronized(lock) and acquires the monitor.
2. Thread 1 calls lock.wait().
3. Thread 1 releases the monitor and enters the WAITING state.
4. Thread 2 acquires the monitor and calls lock.notify().
5. Thread 1 becomes eligible to wake up, but cannot continue immediately because Thread 2 still holds the monitor.
6. Thread 2 exits the synchronized block and releases the monitor.
7. Thread 1 reacquires the monitor and continues after wait().
Important interview point: notify() does not release the monitor. The notifying thread releases it 
when it exits the synchronized block (or otherwise releases the monitor).

 */
/*
wait() vs sleep()
Feature							wait()					sleep()
----------------------------------------------------------------
Releases monitor?				Yes						No
Belongs to						Object					Thread
Requires synchronized block?	Yes						No
Can be interrupted?				Yes						Yes
Purpose							Thread communication	Pause execution
*/