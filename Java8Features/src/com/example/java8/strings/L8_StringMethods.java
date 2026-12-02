package com.example.java8.strings;

public class L8_StringMethods {

	public static void main(String[] args) {
		/*
		 * 	length() - returns number of characters in a string
		 * 	charAt() - Returns character at the specified index
			substring() - extracts a portion of a String.
			indexOf() and contains()
			startsWith() and endsWith()
			trim() and strip()		
			replace() and split()
			toCharArray()		
			isEmpty() and isBlank()
		 */
		//length()
		String name = "Geetha";
		System.out.println(name.length()); //6
		
		//charAt(index)
		//last character index is length() - 1
		System.out.println(name.charAt(0)); //G
		System.out.println(name.charAt(3)); //t
		System.out.println(name.charAt(5)); //a
		
		String employeeName = "Geetha";

		System.out.println(employeeName.length()); //6 -returns the total number of characters.
		System.out.println(employeeName.charAt(2)); //e -returns the character at the specified index.
		System.out.println(employeeName.charAt(employeeName.length() - 1)); //a The last character is always at length() - 1.
		
		//To retrieve the first and last characters without hardcoding indexes:
		char first = employeeName.charAt(0);
		char last = employeeName.charAt(employeeName.length() - 1);
		
		//substring() - extracts a portion of a String.
		//1. subString(beginIndex) - Extracts characters from the given index until the end.
		String technology = "SpringBoot";
		System.out.println(technology.substring(6)); //Boot
		
		//2. substring(beginIndex, endIndex) - Extracts characters from the starting index up to, but excluding, the ending index.
		//the starting index is included, but the ending index is excluded.
		String technology1 = "SpringBoot";
		System.out.println(technology1.substring(0, 6)); //Spring
		
		String employee = "EmployeeManagement";

		System.out.println(employee.substring(8)); //Management - extracts characters from given index to end
		System.out.println(employee.substring(0, 8)); //Employee - extracts character from begin index to end index excluded
		System.out.println(employee.substring(8, 18)); //Management
		
		//indexOf()- Returns the index of the first occurrence of a character or substring
		// if index not fount returns -1
		
		//contains() - Checks whether a String contains a particular sequence of characters
		//It returns a boolean (true or false).
		String employee1 = "Geetha Muniswamy";

		System.out.println(employee1.indexOf('a')); //5
		System.out.println(employee1.indexOf("Mun")); //7
		System.out.println(employee1.indexOf("Java")); //-1
		System.out.println(employee1.contains("Geetha")); //true
		System.out.println(employee1.contains("geetha")); //false
		
		/*
		 * Difference between indexOf() and contains()
			Method			Return type		Purpose
			indexOf()		int				Returns position, or -1 if not found
			contains()		boolean			Returns true or false
		 */
		
		String employeeName1 = "Geetha Muniswamy";

		if (employeeName1.contains("Mun")) {
		    System.out.println("Employee found");
		}
		
		//startsWith() - Checks whether a String starts with the specified text		
		//endsWith() - Checks whether a String ends with the specified text
		//These methods are useful for validating employee names, email addresses, and file names.
		//Both methods return boolean values and are case-sensitive.
		String employee2 = "Geetha Muniswamy";
		String email = "geetha@gmail.com";

		System.out.println(employee2.startsWith("Gee")); //true
		System.out.println(employee2.startsWith("gee")); //false
		System.out.println(employee2.endsWith("samy")); //false
		System.out.println(email.endsWith(".com")); //true
		System.out.println(email.startsWith("Geetha")); //false
		
		//trim() and strip()
		//These methods remove unwanted whitespace from the beginning and end of a String.
		//Both method returns new string without modifying original string
		//useful to validate employees name, email or processing user input
		//trim() - Limited Unicode whitespace support
		//strip() - Better Unicode support
		String employeeName3 = "   Geetha   ";
		employeeName3 = employeeName3.strip();
		System.out.println(employeeName3); //Geetha
		
		String name1 = "   Java Backend   ";

		System.out.println(name1.trim().length()); //12 - trim the white space and then returns number of character in string
		System.out.println(name1.strip().startsWith("Java")); //true - returns boolean
		System.out.println(name1.length()); //18 - counts the whitespace character too.
		
		//String manipulation
		//replace() - Replaces characters or a literal sequence of characters.
		//replaceAll() - Replaces text matching a regular expression (regex).
		String employee4 = "Java Developer123";
		String result = employee4.replace("Java", "Spring");
		System.out.println(result);  //Spring Developer
		System.out.println(employee4.replace('e', 'a')); //Java Davalopar
		String phone = "123-456-7890";
		System.out.println(phone.replaceAll("-", "")); //1234567890
		System.out.println(employee4.replaceAll("[0-9]", "")); //Java Developer
		
		String employee5 = "Geetha123";

		System.out.println(employee5.replace("123", "456")); //Geetha456
		System.out.println(employee5.replaceAll("[0-9]", "")); //Geetha
		System.out.println(employee5.replace('e', 'a')); //Gaatha123
		
		//split() - divides a String into an array of Strings based on a delimiter or regular expression
		//split returns String[]
		//delimitor is a regular expression. For example: space(" ") comma(,) dot(.) hyphen (-)
		
		String employeeDetails = "Geetha,IT,75000";

		String[] details = employeeDetails.split(",");

		System.out.println(details[0]); //Geetha
		System.out.println(details[1]); //IT
		System.out.println(details[2]); //75000
		System.out.println(details.length); //3
		
		//toCharArray() - converts String into a character array char[]
		
		String myName = "Geetha";
		char[] namecharacters = myName.toCharArray();
		for(char ch: namecharacters) {
			System.out.println(ch);
		}
		//String is immutable whereas char is mutable.
		//You can modifiy individual elements of a character array
		char[] characters = {'J', 'a', 'v', 'a'};
		characters[0] = 'K';
		System.out.println(characters); //Kava
		
		//isEmpty() and isBlank()
		//These methods are important when validating user input in real-world applications.
		
		//isEmpty() - checks whether the String length is zero
		String a1 = "";
		String a2 = " ";

		System.out.println(a1.isEmpty());//true
		System.out.println(a2.isEmpty());//false
		
		//isBlank() - java 11+ Checks whether a String is empty or contains only whitespace characters.
		String n1 = "";
		String n2 = " ";
		String n3 = "   ";
		String n4 = "Geetha";

		System.out.println(n1.isBlank()); //true
		System.out.println(n2.isBlank());//true
		System.out.println(n3.isBlank());//true
		System.out.println(n4.isBlank());//false
		
		String eN = "   ";

		if (eN.isBlank()) {
		    System.out.println("Employee name is required");
		}
		
		String s1 = "";
		String s2 = " ";
		String s3 = "Java";

		System.out.println(s1.isEmpty()); //true
		System.out.println(s2.isEmpty()); //false - checks whether the String length is zero
		System.out.println(s2.isBlank()); //true - checks for white space or empty string
		System.out.println(s3.isBlank()); //false
		System.out.println(s3.isEmpty()); //false
	}

}
