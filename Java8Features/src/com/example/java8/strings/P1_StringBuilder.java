package com.example.java8.strings;

public class P1_StringBuilder {

	public static void main(String[] args) {
		
		StringBuilder employeeDetails = new StringBuilder();

		employeeDetails.append("Employee Name: ");
		employeeDetails.append("Geetha");

		employeeDetails.append(" | Department: ");
		employeeDetails.append("IT");

		employeeDetails.append(" | Salary: ");
		employeeDetails.append(75000);

		System.out.println(employeeDetails);
		//append() , insert()
		StringBuilder empProject = new StringBuilder("Employee");
		empProject.append(" Management").append(" System");
		empProject.insert(19, " Spring Boot");
		System.out.println(empProject);
		
		//delete(startIndex, endIndex), replace(startIndex, endIndex, "new text")
		StringBuilder sb = new StringBuilder("Java Spring Hibernate");
		sb.delete(5, 11);
		//System.out.println(sb);
		sb.replace(5, 15, "Spring Boot");
		System.out.println(sb);
		
		//reverse(), toString()
		StringBuilder emp = new StringBuilder("EmployeePayroll");
		emp.reverse();
		String result = emp.toString();
		System.out.println(result);

	}

}
