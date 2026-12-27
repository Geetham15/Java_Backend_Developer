package com.example.java8.jvm;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;

import com.example.java8.model.Employee;

/*
 PhantomReference is the most advanced of the four reference types.

Its purpose is different from the other references.
- get() always returns null.
- It does not let you retrieve the original object.
- It is used with a ReferenceQueue.
- It can notify your application when the object has reached the phantom-reachable stage.
 */
public class JR4_PhantomReferenceExample {

	public static void main(String[] args) {
		Employee emp = new Employee(101, "David", "IT", 65000);

        ReferenceQueue<Employee> queue =
                new ReferenceQueue<>();

        PhantomReference<Employee> phantomRef =
                new PhantomReference<>(emp, queue);

        System.out.println(phantomRef.get()); //null

        emp = null;

        System.out.println("Strong reference removed");

	}

}
/*

Notice that get() returns null even though the Employee object may still be alive.

A phantom reference is enqueued only after the object becomes phantom-reachable 
and the JVM processes it. It is not a way to access or resurrect the object.

For managing resources such as files or database connections, 
prefer try-with-resources and AutoCloseable. Phantom references are a specialized mechanism.
*/