package com.example.java8.stringsProblems;

import java.util.HashMap;
import java.util.Map;

//Exercise 7: Two strings are anagrams if they contain exactly the same characters with the same frequencies, but possibly in a different order.
public class P7_CheckWhetherTwoStringsAreAnagrams {

	public static void main(String[] args) {
		//Test 1 - Expected output: The strings are anagrams
		//String str1 = "listen";
		//String str2 = "silent";
		
		//Test 2 - Expected output: The Strings are not anagrams
		//String str1 = "hello";
		//String str2 = "world";
		
		//Test 3 - Expected output: The Strings are not anagrams
		String str1 = "aabb";
		String str2 = "abbb";		
		
		boolean isAnagram = true;
		
		//Check string length
		if(str1.length() != str2.length()) {
			System.out.println("The strings are not anagrams");
		    return;
		}
		
		//count character frequency of first string
		Map<Character, Integer> frequency = new HashMap<>();
		for(int i=0; i<str1.length();i++) {
			char ch = str1.charAt(i);
			frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
		}
		System.out.println(frequency);
		
		//Process second string
		/* for every character in str2, reduce the count in map by 1.
		 *  - If character exists, decrement count by 1
		 *  - If character not exists, the strings are not anagrams
		 */
		for(int i=0; i<str2.length(); i++) {
			char ch = str2.charAt(i);
			/*
			 * The final frequency validation is essential because two strings can have the 
			 * same length and contain the same distinct characters but have different character 
			 * counts.
			 */
			// sometimes the map value may have -ve values so must check the value > 0 
			if(frequency.containsKey(ch)  && frequency.get(ch) > 0) {
				frequency.put(ch, frequency.get(ch) - 1);
			}else {
				isAnagram = false;
				break;
			}
		}
		if (isAnagram && frequency.values().stream().allMatch(count -> count == 0)) {
		    System.out.println("The strings are anagrams");
		} else {
		    System.out.println("The strings are not anagrams");
		}
	}

}
