package com.example.java8.multithreading.concurrency;

import java.util.concurrent.Executor;

/*
 * Java provides Executor Framework to manage task execution
 * Executor is an interface that provides one main method
 * void execute(Runnable command)
 */
public class L1_ExecutorExample {

	public static void main(String[] args) {
		
		Executor executor = command -> {
			new Thread(command).start();
		};

		//here submit a task using execute()
		executor.execute(() -> System.out.println("Employee processing"));
	}

}
