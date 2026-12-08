package com.example.java8.multithreading.basics;

public class SynchronizedBlockExample {

	static int counter = 0;

	public void increment() {
		synchronized (this) {
			counter++;
		}
	}

	public static void main(String[] args) throws InterruptedException {

		SynchronizedBlockExample sbe = new SynchronizedBlockExample();
		Runnable task = () -> {
			for (int i = 0; i < 1000; i++) {
				sbe.increment();
			}
		};

		Thread t1 = new Thread(task);
		Thread t2 = new Thread(task);

		t1.start();
		t2.start();

		t1.join();
		t2.join();

		System.out.println("Counter: " + counter);
	}

}
