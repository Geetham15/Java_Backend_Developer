package com.example.java8.stringsProblems;

public class P10_FindLongestWordInASentence {

	public static void main(String[] args) {
		
		String sentence = "Java is a powerful programming language";
		
		String[] words = sentence.split(" ");
		
		String longestWord = "";
		int maxLength = 0;
		
		for(String word : words) {
			
			//Compare word length
			if(word.length() > maxLength) {
				//Update longestWord and maxLength
				maxLength = word.length();
				longestWord = word;
			}
			
		}
		System.out.println("Longest word: " + longestWord);
		System.out.println("Length: " + maxLength);

	}

	//if(word.length() > maxLength) if two word have same length, this preserves the first word encountered
	//if(word.length() >= maxLength) this gives the last occurence of word in sentence
}
