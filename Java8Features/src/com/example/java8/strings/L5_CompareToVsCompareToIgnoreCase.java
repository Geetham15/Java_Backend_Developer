package com.example.java8.strings;

import java.util.Arrays;
import java.util.List;

//These methods are used to compare Strings lexicographically (dictionary order).
//compareTo() checks lexicographical ordering
public class L5_CompareToVsCompareToIgnoreCase {

	public static void main(String[] args) {
		
		String name1 = "Apple";
		String name2 = "Banana";
		String name3 = "Apple";

		//compareTo()
		System.out.println(name1.compareTo(name2)); //-1
		System.out.println(name2.compareTo(name1)); //1
		System.out.println(name1.compareTo(name3)); //0
		/*
		 * The important rules are:
			- Negative result → First String comes before the second.
			- Positive result → First String comes after the second.
			- Zero → Both Strings are equal.
			Important: compareTo() does not always return exactly -1 or 1. It returns the difference between the 
			first pair of unequal characters (using their Unicode values).
		 */
		System.out.println("Apple".compareTo("Banana"));
		//The result is -1 because A (65) minus B (66) equals -1.
		
		//compareToIgnoreCase()
		String str1 = "Java";
		String str2 = "JAVA";

		System.out.println(str1.compareTo(str2)); //32 [ For A: 97 - 65 = 32]
		System.out.println(str1.compareToIgnoreCase(str2)); //0
		
		List<String> employees = Arrays.asList(
			    "Geetha", "Arun", "David", "Priya"
			);

			employees.sort(String::compareTo);

			System.out.println(employees);  //[Arun, David, Geetha, Priya]
			
			String s1 = "Java";
			String s2 = "Java";
			String s3 = "Python";
			String s4 = "java";

			System.out.println(s1.compareTo(s2)); //0 - both strings have equal content
			System.out.println(s1.compareTo(s3)); // -Negative value - first string comes before the second
			System.out.println(s3.compareTo(s1)); // positive value 
			System.out.println(s1.compareToIgnoreCase(s4)); // 0 - case ignore
			
			System.out.println("Java".compareTo("Python")); //-6
			//the Unicode value of J (74) minus P (80) is -6.
	}

}
