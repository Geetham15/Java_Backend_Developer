package com.example.employeepayroll;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.example.java8.model.Employee;

public class ArrayStringPractice {

	public static void main(String[] args) {

		List<Employee> employees = Arrays.asList(new Employee(1, "Geetha", "IT", 75000),
				new Employee(2, "John", "HR", 60000), new Employee(3, "David", "Finance", 80000),
				new Employee(4, "geetha", "Testing", 65000));

		// Ex 1: Search employees by name
		String searchName = "GEETHA";

		employees.stream().filter(emp -> emp.getName().equalsIgnoreCase("GEETHA")).forEach(System.out::println);

		// Ex 2: Validate Employee Names
		/*
		 * Requirement: An employee name must: 1. Not be null. 2. Not be empty. 3. Not
		 * contain only spaces. 4. Contain only alphabetic characters and spaces.
		 */
		boolean isValidEmployeeName = isValidEmployeeName(searchName);
		System.out.println(isValidEmployeeName("Geetha"));
		System.out.println(isValidEmployeeName("John Smith"));
		System.out.println(isValidEmployeeName(""));
		System.out.println(isValidEmployeeName("   "));
		System.out.println(isValidEmployeeName("John123"));
		System.out.println(isValidEmployeeName(null));
		
		//Ex 3: Find duplicate employee names
		System.out.println("Find duplicate employee names");	
		Map<String,Long> empByName = employees.stream()
		.collect(Collectors.groupingBy(emp -> emp.getName().toLowerCase(),Collectors.counting()));
		
		//print only duplicate names
		empByName.entrySet().stream()
	    .filter(entry -> entry.getValue() > 1)
	    .forEach(entry ->
	        System.out.println(entry.getKey() + " : " + entry.getValue())
	    );
		
		//Ex 4: Sort employee names alphabetically
		System.out.println("Sort employee names alphabetically");
		employees.stream()
		.map(Employee::getName)
		.sorted()
		.forEach(System.out::println);

		//Ex 5:Find employees whose names start with a particular letter
		System.out.println("Find employees whose names start with a particular letter");
		employees.stream().map(Employee::getName).filter(name -> name.toUpperCase().startsWith("G")).forEach(System.out::println);
		
		//Ex 6: Case-insensitive employee matching
		employees.stream().filter(emp -> emp.getName().equalsIgnoreCase("geetha")).forEach(System.out::println);
		
		//Ex 7: Find the longest employee name
		Optional<Employee> longestName = employees.stream().max(Comparator.comparingInt(emp->emp.getName().length()));
		longestName.ifPresent(System.out::println);
		
		//Ex 8: Find the longest employee name and its length
		longestName.ifPresent(emp -> {
		    System.out.println("Employee with longest name: " + emp.getName());
		    System.out.println("Name length: " + emp.getName().length());
		});
		
		//Ex 9: Find employees whose names have more than 5 characters
		employees.stream().filter(emp->emp.getName().length()>5).forEach(System.out::println);
		
		//Ex 10: Find employees by department and name
		System.out.println("Find employees by department and name");
		employees.stream()
		.filter(emp -> emp.getDepartment().equals("IT") && emp.getName().toUpperCase().startsWith("G"))
		.forEach(System.out::println);
		
		//Ex 11: Remove duplicate employee names
		employees.stream().map(Employee::getName).map(String::toLowerCase)
		.distinct().forEach(System.out::println);
		
		//Ex 12: Sort employee names by length
		employees.stream().map(Employee::getName)
		.sorted(Comparator.comparingInt(name -> name.length()))
		.forEach(System.out::println);
		
		//Ex 13: Find the second-longest employee name
		System.out.println("Find the second-longest employee name");
		employees.stream()
		.map(Employee::getName)
		.distinct()
		.sorted(Comparator.comparing(String::length).reversed())
		.skip(1)
		.findFirst()
		.ifPresent(name -> {
			System.out.println("Second-longest employee name: " + name);
	        System.out.println("Name length: " + name.length());			
		});
		
		//Ex 14: Count vowels in all employee names
		/*
		 * Example:
			- Geetha → 3 vowels
			- John → 1 vowel
			- David → 2 vowels
			Expected total: 6
		 */
		long totalVowels = employees.stream()
			    .map(Employee::getName)
			    .flatMapToInt(name -> name.toLowerCase().chars()) //Converts each employee name into a stream of character values and combines them into one stream.
			    .filter(ch -> "aeiou".indexOf(ch) != -1)
			    .count();
		System.out.println("Total number of vowels: " + totalVowels);
	}

	public static boolean isValidEmployeeName(String name) {

		if (name == null) {
			return false;
		}

		String eName = name.strip();

		if (eName.isEmpty()) {
			return false;
		}

		for (int i = 0; i < eName.length(); i++) {

			char ch = eName.charAt(i);

			if (!Character.isLetter(ch) && ch != ' ') {
				return false;
			}
		}

		return true;

	}
}