package com.example.java8.multithreading.concurrency.virtualThread;

public class VirtualThreadExample {

	public static void main(String[] args) throws InterruptedException {
		Thread vt = Thread.ofVirtual().start(() -> {
            System.out.println(
                "Running on: " +
                Thread.currentThread()
                      .isVirtual()
            );
        });

        vt.join();
	}

}
