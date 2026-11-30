package com.example.java8.predicate;

public class EmployeeOperationImplDemo {

	public static void main(String[] args) {
		EmployeeOperationsImpl obj = new EmployeeOperationsImpl();
		obj.calculateSalary();
		obj.displayCompanyName();
		EmployeeOperations.displayPolicy();
	}

}
