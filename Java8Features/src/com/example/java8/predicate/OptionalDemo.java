package com.example.java8.predicate;

import java.util.Optional;

import com.example.java8.model.Employee;

/*
 * Java 8 introduced Optional<T> to represent a value that may or may not be present.

Instead of directly storing a potentially null Employee reference, we can use Optional.

Example:
Optional<Employee> employee = Optional.empty();


This means no Employee object is present.

 */
public class OptionalDemo {

	public static void main(String[] args) {
		
		Employee emp = new Employee(1, "John", "IT", 70000);
		// Optional.of() - value must not be null
		Optional<Employee> employee = Optional.of(emp);
		
		//Optional.ofNullable() - Value may be null
		String name = null;
		Optional<String> employeeName = Optional.ofNullable(name); //safely creates an empty Optional
		
		//Optional.empty() - NO value
		Optional<Employee> oemployee = Optional.empty();
				
		//isPresent - check whether a value exists before using it
		Optional<String> oname = Optional.of("Geetha");
		System.out.println(oname.isPresent());  //true
		
		//ifPresent() - Executes the given action only when a value exists
		oname.ifPresent(System.out::println);
		
		Optional<String> ename = Optional.empty();
		String result = ename.orElse("Unknown Employee");
		System.out.println(result);
		/*
		 * orElse() - the fallback expression is evaluated eagerly, 
		 * even when the Optional already contains a value.
		 * 
		 * orElseGet() - The Supplier executes only when the Optional is empty.
		 * This is lazy evaluation.
		 */
		
		Optional<Employee> emp1 = Optional.of(new Employee(1, "Alex","Finance",45000));
		Employee eresult = emp1.orElseGet(() -> new Employee(2,"geetha","HR",45000));
		
		Optional<Employee> e = Optional.empty();

		Employee er = e.orElseGet(
		    () -> new Employee(2, "Alex", "HR", 50000)
		);

		System.out.println(er.getName()); //Alex
		Optional<Employee> femp = emp1.stream().filter(ee -> ee.getId() == 2).findFirst();
		
		//orElseThrow()
		/*
		 * Employee tresult = e.orElseThrow( () -> new
		 * RuntimeException("Employee not found") );
		 */
		
		//Optional chaining
		Optional<String> myName = Optional.of("Geetha Muniswamy");
		String resultMyName = myName.map(String::toUpperCase)
			    					.filter(value -> value.startsWith("G"))
			    					.orElse("Unknown");
		System.out.println(resultMyName);
		
		Optional<String> name1 = Optional.empty();

		//System.out.println(name1.get()); //NoSuchElementException. Avoid calling get()
		
		Optional<Employee> employee1 = Optional.of(new Employee(1, "Vignesh", "HR", 75000));
		employee1.filter(empx -> empx.getSalary() > 60000)
				 .map(Employee::getName)
				 .map(String::toUpperCase)
				 .ifPresentOrElse(
						 enamex -> System.out.println("Employee: " + enamex), 
						 () -> System.out.println("No matching employee")
						 );
				 
	
	}

}
