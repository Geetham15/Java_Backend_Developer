package com.example.java8.reflection;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

import com.example.java8.model.Employee;

public class L5_MethodReflectionDemo {

	public static void main(String[] args) throws Exception, InvocationTargetException {
		
		Employee employee = new Employee();
		
		Class<?> clazz = employee.getClass();
		
		// To invoke dynamically the parameterized method.
		Method nameMethod = clazz.getDeclaredMethod("setName", String.class);
		
		nameMethod.invoke(employee, "Geetha");
		
		// To read the updated value
		System.out.println(employee.getName());
		
		// Get all declared methods		
		Method[] methods = clazz.getDeclaredMethods();
		
		System.out.println("Total Methods : " + methods.length);
		
		for(Method method: methods) {
			System.out.println("----------------");
			
			System.out.println("Method Name : " + method.getName());
			
			System.out.println("Return Type: " + method.getReturnType().getSimpleName());
			
			System.out.println("Modifiers: " + Modifier.toString(method.getModifiers()));
		}
	}

}
/*
Why do we use String.class instead of "String"?

Because getDeclaredMethod() expects a Class object representing each parameter type, 
not a String containing the type name.

Examples:
Java parameter	Reflection parameter
String			String.class
int				int.class
double			double.class
Employee		Employee.class
*/