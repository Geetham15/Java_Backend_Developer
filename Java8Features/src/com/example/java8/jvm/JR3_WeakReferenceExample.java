package com.example.java8.jvm;

import com.example.java8.model.Employee;
import java.lang.ref.WeakReference;
/*
 A WeakReference does not keep an object alive.

When an object is only weakly reachable, the Garbage Collector can clear 
the weak reference during garbage collection.

The object may still be available before a collection occurs. 
Do not assume it will be cleared immediately.
 */
public class JR3_WeakReferenceExample {

	public static void main(String[] args) {
		Employee emp = new Employee(101, "David", "IT", 65000);

        WeakReference<Employee> weakRef =
                new WeakReference<>(emp);

        emp = null;

        Employee employee = weakRef.get();

        if (employee != null) {
            System.out.println(employee.getName());
        } else {
            System.out.println("Object was cleared");
        }

	}

}
