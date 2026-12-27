package com.example.java8.jvm;

import com.example.java8.model.Employee;
import java.lang.ref.SoftReference;
/*
 * A SoftReference allows an object to remain available while memory is sufficient. 
 * The JVM may clear softly reachable objects when it determines that memory reclamation is needed.
 * */

public class JR2_SoftReferenceExample {

	public static void main(String[] args) {
		Employee emp = new Employee(101, "David", "IT", 65000);

        SoftReference<Employee> softRef =
                new SoftReference<>(emp);

        emp = null;

        Employee employee = softRef.get();

        if (employee != null) {
            System.out.println(employee.getName());
        } else {
            System.out.println("Object was cleared");
        }

	}

}

/*
The exact time when a soft reference is cleared is not predictable.

Real-world use: Historically used for memory-sensitive caches. 
In modern backend applications, prefer a bounded cache with an explicit 
eviction policy rather than relying on SoftReference behaviour.
*/