package com.example.java8.reflection.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// Retention policy and reading annotations using Reflection
//@Retention - Controls how long the annotation is retained.
//@Target - Controls where the annotation can be applied.
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE) // class, interface, enum, record
public @interface EmployeeInfo {

	String name();
	String department();
	int employeeId();
	
}
