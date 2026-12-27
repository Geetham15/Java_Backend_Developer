package com.example.java8.jvm;

import com.example.java8.model.Employee;
/*
 There are four important Java reference types:
1. Strong Reference
2. Soft Reference
3. Weak Reference
4. Phantom Reference
 */
//A strong reference is the normal reference we use when creating Java objects.
/*
 	After assigning null, the Employee object becomes eligible for garbage collection, 
 	assuming no other references exist.

	Real-world use: Normal application objects, employee entities, DTOs, services and collections.
 */
public class JR1_StrongReferenceExample {

	public static void main(String[] args) {
		
		Employee emp = new Employee(101, "David", "IT", 65000);

        emp = null;

        System.out.println("Reference removed");

	}

}
