package com.example.java8.reflection;

import java.lang.reflect.Field;

import com.example.java8.reflection.annotations.ValidSalary;

public class L12_AnnotationTargetDemo {

	@ValidSalary(min = 30000, max = 150000)
	private double salary = 180000;

	public static void main(String[] args) throws Exception {

		L12_AnnotationTargetDemo employee = new L12_AnnotationTargetDemo();
		Class<?> clazz = employee.getClass();

		Field salaryField = clazz.getDeclaredField("salary");

		salaryField.setAccessible(true);

		if (salaryField.isAnnotationPresent(ValidSalary.class)) {

			ValidSalary validation = salaryField.getAnnotation(ValidSalary.class);

			double salary = (double) salaryField.get(employee);

			System.out.println("Minimum Salary: " + validation.min());
			System.out.println("Maximum Salary: " + validation.max());

			if (salary >= validation.min() && salary <= validation.max()) {

				System.out.println("Salary: " + salary);
				System.out.println("Salary validation: PASSED");
			} else {
				System.out.println("Salary: " + salary);
				System.out.println("Salary validation: FAILED");
			}

		}

	}

}
