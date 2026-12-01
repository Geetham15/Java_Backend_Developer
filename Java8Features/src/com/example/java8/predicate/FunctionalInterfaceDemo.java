package com.example.java8.predicate;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

import com.example.java8.model.Employee;


public class FunctionalInterfaceDemo {

	public static void main(String[] args) {
		List<Employee> employees = Arrays.asList(

	            new Employee(1, "John", "IT", 65000),
	            new Employee(2, "Geetha", "HR", 56000),
	            new Employee(3, "David", "IT", 75000),
	            new Employee(4, "Priya", "Finance", 60000)
	        );

	        // 1. Predicate
	        Predicate<Employee> highSalary =
	                emp -> emp.getSalary() > 60000;

	        // 2. Function
	        Function<Employee, String> employeeName =
	                emp -> emp.getName().toUpperCase();

	        // 3. Consumer
	        Consumer<Employee> employeeDetails =
	                emp -> System.out.println(emp);

	        // 4. Supplier
	        Supplier<Employee> defaultEmployee =
	                () -> new Employee(5, "Sam", "IT", 50000);

	        System.out.println("High Salary Employees:");

	        for (Employee emp : employees) {
	            if (highSalary.test(emp)) {
	                System.out.println(emp);
	            }
	        }

	        System.out.println("\nEmployee Names:");

	        for (Employee emp : employees) {
	            System.out.println(employeeName.apply(emp));
	        }

	        System.out.println("\nEmployee Details:");

	        employees.forEach(employeeDetails);

	        System.out.println("\nDefault Employee:");

	        Employee emp = defaultEmployee.get();

	        System.out.println(emp);
	        
	        Predicate<Employee> itCheck = (deparment) -> deparment.equals("IT");
	        employees.stream().filter(itCheck).forEach(System.out::println);
	        //Exercise 2 – Function

	        //Write a Function to convert an employee's name into uppercase.
	        Function<Employee, String > fempName = femp -> femp.getName().toUpperCase();
	        employees.stream().map(fempName).forEach(System.out::println);

	        //Exercise 3 – Consumer

	        //Write a Consumer to print employee names.
	        Consumer<Employee> printEmployeeName = cemp -> System.out.println(cemp.getName());
	        employees.stream().forEach(System.out::println);
	        //Exercise 4 – Supplier

	        /*Write a Supplier to create this employee:
	        - ID: 10
	        - Name: Alex
	        - Department: Finance
	        - Salary: 70000
	        */
	        Supplier<Employee> sEmployee = () -> new Employee(5, "John Smith", "IT", 50000);
			Employee semp = sEmployee.get();

			System.out.println(semp);
			//Find employees belonging to IT and print their names in uppercase.
			employees.stream().filter(e -> e.getDepartment().equals("IT"))
								.map(e -> e.getName().toUpperCase())
								.forEach(System.out::println);
			Predicate<Employee> itHighSalary =
			        emp1 -> emp1.getDepartment().equals("IT")
			                && emp1.getSalary() > 60000;

			Function<Employee, String> upperName =
			        emp1 -> emp1.getName().toUpperCase();

			employees.stream()
			        .filter(itHighSalary)
			        .map(upperName)
			        .forEach(System.out::println);
	}

}
