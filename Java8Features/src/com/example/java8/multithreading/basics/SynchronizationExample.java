package com.example.java8.multithreading.basics;

public class SynchronizationExample {

	static int counter = 0;

    public static synchronized void increment() {
        counter++;
    }

    public static void main(String[] args)
            throws InterruptedException {

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                increment();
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
/*
 * What does synchronized do? It allows only one thread at a time to execute the
 * synchronized method using the same object's monitor lock. Because increment()
 * is static, its lock belongs to the SynchronizedExample.class object. Thread 1
 * acquires the class monitor lock. Thread 2 attempts to enter the same
 * synchronized static method. Thread 2 enters the BLOCKED state while waiting
 * for the lock. Thread 1 completes the increment and releases the lock. Thread
 * 2 acquires the lock and executes the method.
 * 
 */
