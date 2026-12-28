package com.example.java8.reflection;

import java.lang.reflect.Constructor;

public class L9_PrivateConstructorDemo {

	public static void main(String[] args) throws Exception {
		
		 Class<?> clazz = Employee.class;

	        // Locate private constructor
	        Constructor<?> constructor =
	                clazz.getDeclaredConstructor(String.class);

	        // Enable reflective access
	        constructor.setAccessible(true);

	        // Create object using private constructor
	        Employee employee =
	                (Employee) constructor.newInstance("Geetha");

	        System.out.println("Employee created: "
	                + employee.getName());
	}

}
