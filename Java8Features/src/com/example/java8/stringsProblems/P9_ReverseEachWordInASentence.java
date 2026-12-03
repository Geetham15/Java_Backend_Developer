package com.example.java8.stringsProblems;
//Exercise 9: Reverse Each Word in a Sentence.
//Reverse each individual word, but maintain the original order of the words.
public class P9_ReverseEachWordInASentence {

	public static void main(String[] args) {
		
		String sentence = "Java is powerful";
		//Expected output: avaJ si lufrewop
		
		//Split sentence into words
		String[] words = sentence.split(" ");
		
		//Create StringBuilder
		StringBuilder result = new StringBuilder();
		
		for(String word : words) {
			
			StringBuilder reversedWord = new StringBuilder(word).reverse(); //mutable
			result.append(reversedWord).append(" "); //append reversedWord and space
		}
		System.out.println(result);
	}

}
