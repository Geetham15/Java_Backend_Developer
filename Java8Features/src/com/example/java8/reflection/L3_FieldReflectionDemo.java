package com.example.java8.reflection;

import java.lang.reflect.Field;

import com.example.java8.model.Employee;
//In real Java applications, frameworks such as Spring and Hibernate inspect fields
//and their properties using reflection.
public class L3_FieldReflectionDemo {

	public static void main(String[] args) {
		
		Class<?> clazz = Employee.class;
		
		// Get all fields declared directly in Employee
		Field[] fields = clazz.getDeclaredFields();
		System.out.println("Total Fields: " + fields.length);
		
		Field[] publicFields = clazz.getFields(); //public fields alone
		System.out.println("Total Fields: " + publicFields.length);
		
		for(Field field : fields) {
			System.out.println("---------------------------");
			
			System.out.println("Field Name : " + field.getName()); // returns field name
			
			System.out.println("Field Type : " + field.getType().getSimpleName()); //return field data type
			
			//return modifier information
			System.out.println("Modifiers : " + java.lang.reflect.Modifier.toString(field.getModifiers()));
		}
	}

}

//-getFields() - Gets public fields, including inherited public fields