package com.example.java8.reflection;

import java.lang.reflect.Constructor;

public class L8_ConstructorReflectionDemo {

	public static void main(String[] args) throws Exception {

		Class<?> clazz = Employee.class;

        // Get the no-argument constructor
        Constructor<?> constructor =
                clazz.getDeclaredConstructor();

        // Create Employee object dynamically
        Employee employee =
                (Employee) constructor.newInstance();

        System.out.println("Object created successfully");

        System.out.println("Class Name: "
                + employee.getClass().getSimpleName());
        
        // Parameterized constructor
        Constructor<?> empConstructor = 
        		clazz.getDeclaredConstructor(int.class, String.class, String.class, double.class);
        Employee emp = (Employee) empConstructor.newInstance(101, "Geetha", "Engineering", 75000.0);
        System.out.println("Employee object created successfully");
        
        System.out.println("Class Name : " + emp.getClass().getSimpleName());
        
        System.out.println("Employee ID: " + emp.getId());
        System.out.println("Employee Name: " + emp.getName());
        System.out.println("Department: " + emp.getDepartment());
        System.out.println("Salary: " + emp.getSalary());
	}

}
