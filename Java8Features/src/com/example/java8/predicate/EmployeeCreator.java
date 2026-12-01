package com.example.java8.predicate;

import com.example.java8.model.Employee;

@FunctionalInterface
public interface EmployeeCreator {
	Employee create(int id, String name, String department, double salary);
}
