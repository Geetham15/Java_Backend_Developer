package com.example.java8.reflection;

import com.example.java8.reflection.annotations.EmployeeInfo;

@EmployeeInfo(
		name = "Geetha",
		department = "Engineering",
		employeeId = 101
		)
public class L11_CustomAnnotationDemo {

	public static void main(String[] args) {
		
		Class<?> clazz = L11_CustomAnnotationDemo.class;

        if (clazz.isAnnotationPresent(EmployeeInfo.class)) {

            EmployeeInfo info =
                    clazz.getAnnotation(EmployeeInfo.class);

            System.out.println("Employee Name: " + info.name());
            System.out.println("Department: " + info.department());
            System.out.println("Employee ID: " + info.employeeId());

        } else {
            System.out.println("EmployeeInfo annotation not found");
        }
	}

}
