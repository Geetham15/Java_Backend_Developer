package com.example.java8.reflection;

import com.example.java8.model.Employee;

public class L1_ClassMetadataDemo {

	public static void main(String[] args) {

		// Approach 1: Using .class
		// .class: Obtains the Class object using a class reference.
		//Class represents metadata of a class
		Class<?> class1 = Employee.class;

		// Approach 2: Using getClass()
		// getClass(): Obtains the runtime class of an existing object.
		Employee employee = new Employee();
		Class<?> class2 = employee.getClass();

		// Display metadata
		System.out.println("Class name: " + class1.getName());
		System.out.println("Simple Name: " + class1.getSimpleName());

		System.out.println("Package: " + class1.getPackageName());

		System.out.println("Superclass: " + class1.getSuperclass().getName());

		System.out.println("Number of Fields: " + class1.getDeclaredFields().length);

		System.out.println("Number of Methods: " + class1.getDeclaredMethods().length);

		System.out.println("Same Class: " + (class1 == class2));
	}

}
/*
- getDeclaredFields() includes private, protected and public fields declared directly 
  in the class. It does not include inherited fields.
- getFields() returns only public fields, including inherited public fields.
- getDeclaredMethods() includes methods declared directly in the class, regardless of access modifier.
- getMethods() returns public methods, including inherited public methods.
  
  class1 == class2 -> Both references point to the same class object representing Employee
  in that class loader.
  
  
 * */
