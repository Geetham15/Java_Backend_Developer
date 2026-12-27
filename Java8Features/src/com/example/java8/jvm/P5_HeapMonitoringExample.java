package com.example.java8.jvm;
//Java provides the Runtime class to inspect heap memory.

/*
 	Understand these three terms:
	Method			Meaning
	maxMemory()		Maximum heap the JVM will attempt to use
	totalMemory()	Currently committed heap
	freeMemory()	Unused space within committed heap

Remember:
	Used Heap = Total Memory - Free Memory
 */
public class P5_HeapMonitoringExample {

	public static void main(String[] args) {

		Runtime runtime = Runtime.getRuntime();

		long maxMemory = runtime.maxMemory();
		long totalMemory = runtime.totalMemory();
		long freeMemory = runtime.freeMemory();

		long usedMemory = totalMemory - freeMemory;

		System.out.println("Maximum Heap: " + maxMemory / (1024 * 1024) + " MB");

		System.out.println("Committed Heap: " + totalMemory / (1024 * 1024) + " MB");

		System.out.println("Free Heap: " + freeMemory / (1024 * 1024) + " MB");

		System.out.println("Used Heap: " + usedMemory / (1024 * 1024) + " MB");

	}

}
