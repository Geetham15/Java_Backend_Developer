package com.example.java8.stringsProblems;
//Exercise 11: Count the number of words in a sentence
public class P11_CountNumberOfWordsInSentence {

	public static void main(String[] args) {

		String sentence = "Java is a powerful programming language";
		
		String[] words = sentence.split(" ");
		
		System.out.println("Number of words: " + words.length);

		/*
		 * 	words.length → Number of elements in the array.
			word.length() → Number of characters in an individual String.
			sentence.length() → Number of characters in the entire sentence.
			Array length .length is a field, String length .length() is a method
		 */
	}

}
