package com.example.java8.stringsProblems;

import java.util.HashSet;
import java.util.Set;

//Exercise 8: Remove duplicate characters from a String
/*
 * Hint:
	1. Create a StringBuilder.
	2. Create a Set<Character> to track characters already encountered.
	3. Iterate through the String.
	4. Use set.add(ch) to check whether the character is new.
	5. Append only new characters to the StringBuilder.
 */
public class P8_RemoveDuplicateCharactersFromAString {

	public static void main(String[] args) {
	
		String name = "programming";
		
		StringBuilder distinctString = new StringBuilder();
		
		Set<Character> seen = new HashSet<>(); //HashSet does not allow duplicates and does not maintain order
		
		for (int i = 0; i<name.length(); i++) {
				if(seen.add(name.charAt(i))) { //add returns boolean
					distinctString.append(name.charAt(i)); // StringBuilder efficiently build the string without 
				}										//creating new string object for every append
		}
		System.out.println(distinctString); // stringBuilder maintains result order
	}

}
