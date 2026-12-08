package com.example.java8.multithreading.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class L21_ExecutorServiceExample {

	public static void main(String[] args) {
		
		ExecutorService executor = Executors.newFixedThreadPool(2); // 2 worker thread
		
		Runnable task = () -> {
			for(int i=0; i<5;i++) {
				System.out.println(i +" : "+ Thread.currentThread().getName());
			}
		};
		executor.execute(task);
		executor.execute(task);
		executor.execute(task);
		executor.execute(task);
		
		executor.shutdown();
	}

}
