package com.example.java8.multithreading.concurrency.utilities;

public class L10_DeadLockStarvationLiveLock {

	public static void main(String[] args) {
		/*
		 * A. DeadLock
		 * --------
		 Two threads are executing:
		- Thread 1 holds Lock A and waits for Lock B.
		- Thread 2 holds Lock B and waits for Lock A.
		Both threads are waiting for each other's lock, so neither can proceed.
		
		Prevent deadlock
		----------------
		One common technique is to acquire locks in a consistent order.

		For example, always acquire:
		1. Lock A
		2. Lock B
		Both threads must follow this same order.
		
		Other approaches include:
		- Avoid unnecessary nested locks.
		- Use ReentrantLock.tryLock() with timeouts.
		- Keep synchronized sections short.
		
		
		B. Starvation
		-------------
		Starvation happens when a thread waits for a resource for an extended period because other threads repeatedly get access first.
		Java example
		Imagine a thread pool where several high-priority tasks continuously execute while a low-priority task rarely gets CPU time.
		
		The low-priority thread may experience starvation.
		How to prevent starvation
		- Use fair locks when appropriate.
		- Avoid allowing a few threads to monopolize resources.
		- Keep lock-holding times short.
		- Use appropriate thread scheduling and task management.
		For example, a fair ReentrantLock:
		ReentrantLock lock = new ReentrantLock(true);
				
		The true enables fairness, generally giving waiting threads access in FIFO order.
		
		C. Livelock
		-----------
		Two threads are trying to acquire two locks. Whenever one notices the other is waiting, 
			it releases its lock to allow the other to proceed. The other thread does the same.
		Both threads remain active, but neither makes progress.
		
		How to prevent livelock
			- Introduce randomized backoff delays.
			- Avoid having threads repeatedly react in exactly the same way.
			- Use a clear resource acquisition strategy.
			
		Compare the three concepts
		Concept			What happens?
		Deadlock		Threads are stuck waiting for each other's locks.
		Starvation		A thread repeatedly fails to get access to a resource.
		Livelock		Threads remain active but continuously react without making progress.
		 */

	}

}
