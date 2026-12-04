package com.example.java8.multithreading.basics;

public class ThreadExample {

	public static void main(String[] args) {

		Thread t1 = new Thread(() -> {
			for(int i = 1; i<=5; i++) {
				System.out.print(i);
			}
		});
		Thread t2 = new Thread(() -> {
			for(int i = 6; i<=10; i++) {
				System.out.print(i);
			}
		});
		t1.start();
		t2.start(); //- start() JVM starts a new thread, and that thread executes run()
		//t1.run(); //- run() directly executes like a normal method on the current thread (main thread)
		//Both threads can execute concurrently.
		//The thread scheduler decides which thread gets CPU time.
	}

}
