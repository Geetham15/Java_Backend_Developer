package com.example.java8.reflection;

import java.lang.reflect.Method;

import com.example.java8.model.Employee;

public class L7_PrivateMethodInvocationDemo {

	public static void main(String[] args) throws Exception {

		Employee employee = new Employee();

		Class<?> clazz = employee.getClass();

		// Locate the private method
		Method bonusMethod = clazz.getDeclaredMethod("calculateBonus");

		// Allow reflective access
		bonusMethod.setAccessible(true); // throws IllegalAccessException if not set true

		// Invoke the private method
		bonusMethod.invoke(employee);

		Method annualBonusMethod = clazz.getDeclaredMethod("calculateAnnualBonus", double.class);
		//requests suppression of Java language access checks.
		//It can itself throw InaccessibleObjectException when Java module restrictions prevent access.
		annualBonusMethod.setAccessible(true);
		// Executes the method on the Employee object and stored the return value
		Object annualBonus = annualBonusMethod.invoke(employee, 75000.0);
		
		
		System.out.println("annualBonus : " + annualBonus);
	}

}
