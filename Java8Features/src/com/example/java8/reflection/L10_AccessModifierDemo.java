package com.example.java8.reflection;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class L10_AccessModifierDemo {

	public static void main(String[] args) {

		 Class<?> clazz = Employee.class;

	        System.out.println("EMPLOYEE FIELDS");

	        for (Field field : clazz.getDeclaredFields()) {

	            int modifiers = field.getModifiers();

	            System.out.println(
	                    field.getName() + " : "
	                    + Modifier.toString(modifiers));
	        }

	        System.out.println("\nEMPLOYEE METHODS");

	        for (Method method : clazz.getDeclaredMethods()) {

	            int modifiers = method.getModifiers();

	            System.out.println(
	                    method.getName() + " : "
	                    + Modifier.toString(modifiers));
	        }
	}

}
