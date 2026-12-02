package com.example.java8.strings;

public class L6_StringConcatenation {

	public static void main(String[] args) {

		String firstName = "Geetha";
		String lastName = "Muniswamy";

		//1. Using + operator
		String fullName = firstName + " " + lastName;

		System.out.println(fullName);

		//2. Using concat()
		String fullName1 = firstName.concat(" ").concat(lastName);
		
		//3.Using String.join() - combines multiple strings using a delimiter (separator).
		String fullName2 = String.join(" ", firstName, lastName);
		//Remember: Strings are immutable. Each concatenation produces a new String rather than 
		//modifying the existing String.
		
		//Practice
		String department = "Java";

		department.concat(" Backend"); //A new String object "Java Backend" is created, but the result is not assigned to any variable.

		System.out.println(department); //Java - The variable department refers to the String object "Java"

		department = department.concat(" Backend"); //Java Backend - A new String object is created, and department now refers to that new object.

		System.out.println(department); //Java Backend - 
		
		String result = String.join(",", "IT", "HR", "Finance", "Sales");

		System.out.println(result); //IT,HR,Finance,Sales
		String result1 = String.join("-", "Java", "Spring", "Boot");

		System.out.println(result1);
		String result2 = String.join(" ", "Employee", "Management", "System");

		System.out.println(result2);
		
		//String concatenation inside loops
		String result3 = "";

		for (int i = 1; i <= 5; i++) {
		    result3 = result3 + i;
		}

		System.out.println(result3); //12345
		/*
		 * What happens internally?

			Because String is immutable, every iteration creates a new String object.
			
			For example:
			- Iteration 1: "1"
			- Iteration 2: "12"
			- Iteration 3: "123"
			- Iteration 4: "1234"
			- Iteration 5: "12345"
			For a small loop, this is fine. But for a large loop, repeated String creation can cause 
			unnecessary memory usage and reduce performance.
			
			Java provides StringBuilder to solve this problem.
		 */
	}

}
