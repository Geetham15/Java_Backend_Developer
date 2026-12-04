package com.example.java8.multithreading.basics;
//Runnable Vs Thread
//Approach 2: Implementing Runnable interface
public class EmployeeTask implements Runnable {
	
	@Override
	public void run() {
		System.out.println("Employee processing");
		
	}
	public static void main(String[] args) {
		Thread t1 = new Thread(new EmployeeTask());
		t1.start();
	}

}
