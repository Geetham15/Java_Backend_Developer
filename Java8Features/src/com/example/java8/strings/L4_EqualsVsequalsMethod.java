package com.example.java8.strings;
/*
 * 	== compares object references.
	equals() compares String contents.
 */
public class L4_EqualsVsequalsMethod {

	public static void main(String[] args) {
		// == Vs equals()
		
		String str1 = "Java";
		String str2 = new String("Java");
		String str3 = "java";

		System.out.println(str1 == str2); //false - compares reference 
		System.out.println(str1.equals(str2)); //true - compares content, case-sensitive
		System.out.println(str1.equals(str3)); //false - compares content
		System.out.println(str1.equalsIgnoreCase(str3)); //true - ignores upper/lower case differences
		
		String department1 = "IT";
		String department2 = new String("IT");
		String department3 = "it";

		System.out.println(department1 == department2); //false - compares reference
		System.out.println(department1.equals(department2)); //true - compares content
		System.out.println(department1.equalsIgnoreCase(department3)); //true - compare content and case insensitive
		System.out.println(department2 == department3); //false - compares reference

	}

}
