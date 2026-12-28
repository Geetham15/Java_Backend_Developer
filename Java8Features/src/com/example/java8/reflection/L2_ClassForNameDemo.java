package com.example.java8.reflection;

public class L2_ClassForNameDemo {

	public static void main(String[] args) throws ClassNotFoundException {

		// Fully qualified class name
        String className = "com.example.java8.reflection.Employee";

        // Load class dynamically
        Class<?> clazz = Class.forName(className);

        // Display class metadata
        System.out.println("Class Name: " + clazz.getName());

        System.out.println("Simple Name: " + clazz.getSimpleName());

        System.out.println("Package: " + clazz.getPackageName());

        System.out.println("Superclass: "
                + clazz.getSuperclass().getName());

        System.out.println("Is Interface: " + clazz.isInterface());

        System.out.println("Is Array: " + clazz.isArray());

	}

}
/*
 - Class.forName() does not create an object. It loads and initializes the class, then returns
 its Class object. It does not create an Employee instance.
 - Class.forName("com.example.java8.model.Employee", false, Employee.class.getClassLoader());
 false means load the class without initializing it immediately.
*/