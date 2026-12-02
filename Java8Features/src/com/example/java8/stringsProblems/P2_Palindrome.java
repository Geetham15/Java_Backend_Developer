package com.example.java8.stringsProblems;
//Exercise 2: Check whether a String is a Palindrome
public class P2_Palindrome {

	/*
	 * A palindrome is a word that reads the same forward and backward.
		Examples:
		- MADAM → MADAM (Palindrome)
		- LEVEL → LEVEL (Palindrome)
		- JAVA → AVAJ (Not a palindrome)
		- RADAR → RADAR (Palindrome)
	 */
	
	public static void main(String[] args) {
		String name = "MADAM";
		//output
		//MADAM is a palindrome
		String reverse = "";
		for(int i = name.length() - 1; i >= 0; i--) {
			reverse +=name.charAt(i);
		}
		if(name.equals(reverse)) {
			System.out.println(name + " is a palindrome");
		} else {
			System.out.println(name + " is not a palindrome");
		}

	}

}
