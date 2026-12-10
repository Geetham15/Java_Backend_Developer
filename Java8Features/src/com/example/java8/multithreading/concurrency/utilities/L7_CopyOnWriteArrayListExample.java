package com.example.java8.multithreading.concurrency.utilities;

import java.util.concurrent.CopyOnWriteArrayList;

/*
 *  CopyOnWriteArrayList is a thread-safe implementation of the List interface.

	Its main idea is simple:
	
	Whenever a thread modifies the list, Java creates a new copy of the underlying array.	
	Other threads reading the list can continue using the previous snapshot without being 
	affected by that modification.
	
	2. Real-world example
	Imagine an Employee Management System:
	- Many users view the employee list.
	- Occasionally, an administrator adds or removes an employee.
	There are many read operations but relatively few write operations.
	
	CopyOnWriteArrayList is useful for this type of situation.
 */
public class L7_CopyOnWriteArrayListExample {

	public static void main(String[] args) {
		
		CopyOnWriteArrayList<String> employees = new CopyOnWriteArrayList<>();
		
		employees.add("David");
        employees.add("John");
        employees.add("Mary");

        for (String employee : employees) {

            System.out.println("Reading: " + employee);

            if (employee.equals("John")) {
                employees.add("Peter");
            }
        }

        System.out.println("Final List: " + employees);
		

	}

}
