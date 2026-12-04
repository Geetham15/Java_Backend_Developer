package com.example.java8.multithreading.basics;
//Approach 1: Extend Thread
public class EmployeeThread extends Thread{

	public void run() {
		System.out.println("Employee processing");
	}
	
	public static void main(String[] args) {
		EmployeeThread t1 = new EmployeeThread();
		t1.start();

	}

}
