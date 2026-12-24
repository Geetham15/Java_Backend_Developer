package com.example.java8.jvm;

import com.example.java8.model.Employee;

public class P2_HeapMemoryExample {

	public static void main(String[] args) {
		Runtime runtime = Runtime.getRuntime();

        long maxMemory = runtime.maxMemory();
        long totalMemory = runtime.totalMemory();
        long freeMemory = runtime.freeMemory();

        System.out.println("Maximum Heap: "
                + maxMemory / (1024 * 1024) + " MB");

        System.out.println("Total Heap: "
                + totalMemory / (1024 * 1024) + " MB");

        System.out.println("Free Heap: "
                + freeMemory / (1024 * 1024) + " MB");

        Employee emp = new Employee(101, "David", "IT", 65000);

        System.out.println("Employee: " + emp.getName());

	}

}
/*
 Method	        Meaning
maxMemory()	    Maximum heap the JVM will attempt to use
totalMemory()	Current heap capacity
freeMemory()	Currently unused space within the committed heap
*/
