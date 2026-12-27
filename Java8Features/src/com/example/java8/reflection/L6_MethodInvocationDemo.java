package com.example.java8.reflection;

import java.lang.reflect.Method;

import com.example.java8.model.Employee;

/*
 Try invoking these methods dynamically:
1. setName(String name)
2. getName()
3. setSalary(double salary)
4. getSalary()
Use Method.invoke() for all four methods.
 */
public class L6_MethodInvocationDemo {

	public static void main(String[] args) throws Exception {
		
		Employee employee = new Employee();
		
		Class<?> clazz = employee.getClass();
		
		Method nameSetter = clazz.getDeclaredMethod("setName", String.class);
		nameSetter.invoke(employee, "Geetha");
		Method nameGetter = clazz.getDeclaredMethod("getName");
		Object name = nameGetter.invoke(employee);
		
		// Invoke salary setter
		Method salarySetter = clazz.getDeclaredMethod("setSalary", double.class);
		salarySetter.invoke(employee, 75000.0);
		
		 // Invoke salary getter
		Method salaryGetter = clazz.getDeclaredMethod("getSalary");
		Object salary = salaryGetter.invoke(employee);
		
		System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
	}

}
