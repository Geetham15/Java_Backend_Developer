package com.example.java8.jvm;

import java.util.Map;
import java.util.WeakHashMap;

import com.example.java8.model.Employee;
/*
 * 
 A WeakHashMap holds its keys weakly. When a key is no longer strongly reachable elsewhere, 
 its entry can be removed during garbage collection and map maintenance.

Important: Do not expect employeeMap.size() to become zero immediately after setting emp = null.
 */
public class JR3_WeakHashMapExample {

	public static void main(String[] args) {

		Map<Employee, String> employeeMap = new WeakHashMap<>();

        Employee emp = new Employee(101, "David", "IT", 65000);

        employeeMap.put(emp, "Developer");

        System.out.println(employeeMap.size());

        emp = null;

        System.out.println("Employee reference removed");
	}

}
