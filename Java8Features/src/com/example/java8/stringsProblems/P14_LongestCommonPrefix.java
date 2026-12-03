package com.example.java8.stringsProblems;
//Exercise 14: Longest Common Prefix
//Hint: Compare characters at the same index in all strings. Stop when one string differs or reaches its end.
public class P14_LongestCommonPrefix {

	public static void main(String[] args) {

		String[] words = {"flower", "flow", "flight"};
		// Longest common prefix: fl
		
		//String[] words = {"dog", "cat", "fish"};  // no common prefix, so prefix string is empty
		
		String prefix = words[0]; // Assume first word is the prefix
		
		for(int i = 1; i<words.length; i++) { // Start the loop from 1, because already assigned the first word as prefix
			while (!prefix.isEmpty() && !words[i].startsWith(prefix)) { // java returns true for empty string and goes to infinite while loop
				prefix = prefix.substring(0, prefix.length() - 1);
			}
		}
		System.out.println("Longest common prefix: " + prefix);
		
		//An empty string is considered a prefix of every string.
		"Java".startsWith("");       // true
		"Hello".startsWith("");      // true
		"Programming".startsWith("") ;// true
	}

}
