package com.example.java8.predicate;

public interface EmployeeOperations {
	
	void calculateSalary(); //exactly 1 abstract method
	
	default void displayCompanyName() {
		System.out.println("ABC Technologies");
	}
	static void displayPolicy() {
		System.out.println("Annual salary review");
	}
}
