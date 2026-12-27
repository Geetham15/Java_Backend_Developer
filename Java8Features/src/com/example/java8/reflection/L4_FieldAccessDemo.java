package com.example.java8.reflection;

import java.lang.reflect.Field;

import com.example.java8.model.Employee;

public class L4_FieldAccessDemo {

	public static void main(String[] args) throws Exception {
		
		Employee employee = new Employee();
		
		Class<?> clazz = employee.getClass();
		
		// Access private salary field
		Field salaryField = clazz.getDeclaredField("salary");
		Field nameField = clazz.getDeclaredField("name");
		// Allow reflective access when permitted by Java's access rule.
		salaryField.setAccessible(true);
		nameField.setAccessible(true);
		
		// Set salary value
		salaryField.set(employee,  75000.0);
		nameField.set(employee, "Geetha");
		
		// Read salary value
		double salary = (double) salaryField.get(employee);
		String name = (String) nameField.get(employee);
		
		System.out.println("Updated Salary: " + salary);
		System.out.println("Updated Name: " + name);

	}

}
