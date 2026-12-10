package com.example.java8.multithreading.concurrency.utilities;
/*
 * Requirements:
	1. Create a CopyOnWriteArrayList<String>.
	2. Add three employees: David, John, Mary.
	3. Create a reader thread that iterates over the list.
	4. When the reader reaches John, add Peter to the list.
	5. Print each employee during iteration.
	6. Print the final list after iteration.

 */
/*
 * - Thread safe
 * - Separation of responsibilities
 * - Avoid unnecessary modifications
 * - Proper exception handling
 * - Clear logging
 * - Concurrent reading and writer behaviour
 */

/*
 * 	Every successful modification creates a new underlying array and copies the existing elements.
	For example, if a list contains 10,000 employees, adding one employee requires copying the existing array.
	That's why CopyOnWriteArrayList is best suited for read-heavy and write-light applications.
 */
//Production code practice
import java.util.concurrent.CopyOnWriteArrayList;

public class P6_CopyOnWriteArrayListEmployeeExample {

	private static final CopyOnWriteArrayList<String> employees = 
			new CopyOnWriteArrayList<>();
	
	//add Employee - writer
	public static void addEmployee(String employee) {
		if(employee == null || employee.isBlank()) {
			throw new IllegalArgumentException("Employee name cannot be empty");
		}
		if(employees.addIfAbsent(employee)) {
			System.out.println("Employee added: " + employee);
		}else {
			System.out.println("Employee already exists: " + employee);
		}
	}
	
	//display employee - reader
	public static void displayEmployees() {
		System.out.println("Reading employee records.....");
		for(String employee : employees) {
			System.out.println(Thread.currentThread().getName() + " reading: " + employee);
		}
	}
	
	public static void main(String[] args) throws InterruptedException {

		addEmployee("David");
		addEmployee("John");
		addEmployee("Mary");
		
		Thread reader1 = new Thread(P6_CopyOnWriteArrayListEmployeeExample::displayEmployees, "reader - 1");
		Thread reader2 = new Thread(P6_CopyOnWriteArrayListEmployeeExample::displayEmployees, "reader - 2");
		Thread writer1 = new Thread(()->{
			addEmployee("Peter");
			addEmployee("John");
		}, "writer - 1");
		
		reader1.start();
		reader2.start();
		writer1.start();
		
		reader1.join();
		reader2.join();
		writer1.join();
		
		System.out.println("Final employee list: " + employees);

	}

}
