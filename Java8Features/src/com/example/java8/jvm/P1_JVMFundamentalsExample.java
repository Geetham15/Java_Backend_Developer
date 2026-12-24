package com.example.java8.jvm;

public class P1_JVMFundamentalsExample {
	static String applicationName = "Employee Management";
	
	public static void main(String[] args) {
	
		System.out.println("Application: " + applicationName);

        System.out.println("Java Version: " +
                System.getProperty("java.version"));

        System.out.println("JVM Name: " +
                System.getProperty("java.vm.name"));

        System.out.println("Java Vendor: " +
                System.getProperty("java.vendor"));

        System.out.println("Maximum Heap Memory: " +
                Runtime.getRuntime().maxMemory() / (1024 * 1024)
                + " MB");

	}

}
