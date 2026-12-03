package com.example.java8.stringsProblems;

import java.util.HashSet;
import java.util.Set;

//Exercise 13: Longest substring without repeating characters
//Sliding Window Technique
//A substring is a continuous sequence of characters from a String.
/*
 * 	HashSet<Character> to track characters.
	Two pointers: left and right.
	A sliding window to maintain unique characters.
 */
public class P13_LongestSubStringWithoutRepeatingCharacters {

	public static void main(String[] args) {
		
		//String name = "abcabcbb";
		
		/*	Expected Output:
		 * 	Longest substring: abc
			Length: 3
		 */
		
		String name = "pwwkew";
		/*	Expected Output:
		 * 	Longest substring: wke
			Length: 3
		 */
		Set<Character> seen = new HashSet<>();
		
		int left = 0;
		int maxLength = 0;
		int startIndex = 0; 
		
		for(int right = 0; right<name.length(); right++) {
			char ch = name.charAt(right);
			
			//While duplicates exists
			while(seen.contains(ch)) {
				// Remove character from left position
				seen.remove(name.charAt(left));
				// move left pointer forward
				left++;
			}
			
			//Add current character to Set
			seen.add(ch);
			// Calculate current window length
			int currentLength = right - left + 1;
			// Update maxLength if necessary
			//maxLength = Math.max(maxLength, currentLength);
			if(currentLength > maxLength) {
				maxLength = currentLength;
				startIndex = left; //whenever find the longer substring, save the starting position
			}
		}
		String longestSubstring = name.substring(startIndex, startIndex + maxLength);
		
		System.out.println("Longest substring: " + longestSubstring);
		System.out.println("Maximum length: " + maxLength);
		
	}

}

//if(currentLength >= maxLength) { - gives the last substring with same length. output : kew
