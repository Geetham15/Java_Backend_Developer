package com.example.java8.multithreading.concurrency.utilities;

import java.util.concurrent.ConcurrentHashMap;

/*
 * ConcurrentHashMap is a thread-safe implementation of the Map interface.
 * It allows multiple thread to read and update the map safely without requiring you to synchronize
 * every operation manually.
 * 
 * Method				Purpose
	put()				Add or update an entry
	get()				Retrieve a value
	putIfAbsent()		Add only if the key is absent
	remove()			Remove an entry
	computeIfAbsent()	Compute and add a value if missing
	merge()				Combine a new value with an existing value

 */
public class L6_ConcurrentHashMapExample {

	public static void main(String[] args) {

		ConcurrentHashMap<Integer, String> employees = new ConcurrentHashMap<>();
		
		employees.put(101,  "David");
		employees.put(102,  "John");
		employees.putIfAbsent(101, "John"); //cannot overwrite.This is atomic operation in concurrentHashMap
		employees.computeIfAbsent(101, id -> "Mary"); // adds a value only when the key doen't exist.
		employees.compute(101,
		        (id, name) -> name + " Brown");
		employees.compute(103,
		        (id, name) -> name + " Brown"); // calculates a new value for an existing or absent key
		System.out.println(employees.get(101));
		System.out.println(employees.get(103));
		
		ConcurrentHashMap<Integer, Double> salaries =
		        new ConcurrentHashMap<>();

		salaries.put(101, 50000.0);
		salaries.put(102, 60000.0);

		salaries.compute(101, (id, salary) -> salary + 5000); //performs update for the key automatically

		System.out.println(salaries.get(101)); //55000.0
		
		//merge - useful for counting occurrences or accumulating values
		ConcurrentHashMap<String, Integer> departmentCount =
		        new ConcurrentHashMap<>();

		departmentCount.merge("IT", 1, Integer::sum);
		departmentCount.merge("IT", 1, Integer::sum);
		departmentCount.merge("HR", 1, Integer::sum);

		System.out.println(departmentCount); //{IT=2, HR=1}
	}

}
