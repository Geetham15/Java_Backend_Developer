package com.example.java8.stringsProblems;

import java.util.Arrays;

/*
 * 	Check whether both Strings have the same length.
	Convert both Strings into character arrays.
	Sort both character arrays.
	Compare the sorted arrays.
	If they are equal, the Strings are anagrams.
 */

/* Few list to check
 * Anagrams
 * listen - silent, earth - heart, race - care, below - elbow, night - thing, save - vase, state - taste, inch - chin
 * Anagrams - with space
 * Dormitory - Dirty Room, School Master - The Classroom, The Eyes - They See, Astronomer - Moon Starer
 */
public class P71_CheckWhetherTwoStringsAreAnagrams {

	//Anagrams using sorting
	public static void main(String[] args) {
		
		//Test 1 - caseinsensitive
		String str1 = "Listen";
		String str2 = "Silent";
		
		//Test 2 - Remove spaces
		//String str1 = "Dormitory";
		//String str2 = "Dirty Room";
		
		str1 = str1.toLowerCase().replaceAll("\\s", "");
		str2 = str2.toLowerCase().replaceAll("\\s", "");
		
		//check for string length
		if(str1.length() != str2.length()) {
			System.out.println("The strings are not anagrams");
			return;
		}
		
		//convert strings into a character array
		char[] arr1 = str1.toCharArray();
		char[] arr2 = str2.toCharArray();
		
		
		//sort both arrays
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		
		//Compare the sorted arrays, if they are equal, then they are anagrams
		if(Arrays.equals(arr1, arr2)) {
			System.out.println("The strings are anagrams");
		} else {
			System.out.println("The strings are not anagrams");
		}
		
	}

}
