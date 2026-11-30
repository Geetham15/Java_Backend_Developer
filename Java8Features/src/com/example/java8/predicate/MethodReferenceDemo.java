package com.example.java8.predicate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

import com.example.java8.model.Employee;
//A method reference is a shorter way of writing a lambda expression when the lambda simply calls 
//an existing method.
//ClassName::methodName
/*Type																		Syntax
Static method reference													ClassName::staticMethod
Instance method reference of a particular object						object::instanceMethod
Instance method reference of an arbitrary object of a particular type	ClassName::instanceMethod
 * 
 */
public class MethodReferenceDemo {

	public static void main(String[] args) {
		
		
		List<String> names = Arrays.asList("John", "Geetha", "vanathi","david");
		names.forEach(System.out::println);
		
		List<Employee> employees = new ArrayList<>(Arrays.asList(
				new Employee(1, "John", "IT", 60000),
				new Employee(2, "David", "HR", 40000), 
				new Employee(3, "Mary", "IT", 75000),
				new Employee(4, "Peter", "Finance", 45000), 
				new Employee(5, "Sarah", "HR", 65000))
				);
		
		//Static method reference
		Function<String, String> upper = String::toUpperCase;
		Function<String,Integer> length = String::length;
		Function<String, Integer> number = Integer::parseInt; //Integer is a class, parseInt is a static method
		System.out.println(number.apply("100"));
		System.out.println(upper.apply("geetha"));
		System.out.println(length.apply("geetha"));
		
		//Instance method reference
		String message = "hello java";
		Supplier<String> result = message::toUpperCase;
		System.out.println(result.get());
		
		//Method reference with of an arbitrary object of a particular type
		employees.stream().map(Employee::getName)
							.map(String::toUpperCase)
							.forEach(System.out::println);
		
		//Constructor reference
		//A constructor reference is a shorthand way to create objects using a constructor.
		//Syntax: ClassName::new
		
		//Using lambda expression
		//Supplier<Employee> employeeSupplier = () -> new Employee(10, "Alex","Finance",10000);
		
		//Using constructor reference
		Supplier<Employee> cempSupplier = Employee::new; // this will execute only if have default constructor
		Employee cemp = cempSupplier.get();
		System.out.println(cemp);
		
		EmployeeCreator creator = Employee::new; //refers to Employee constructor whose parameter match create() method
		Employee emp = creator.create(10, "Alex", "Finance", 10000.00);
		System.out.println(emp);

	}

}
