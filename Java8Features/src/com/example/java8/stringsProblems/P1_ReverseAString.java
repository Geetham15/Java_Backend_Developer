package com.example.java8.stringsProblems;

//Exercise 1: Reverse a string
public class P1_ReverseAString {

	public static void main(String[] args) {

		String name = "Geetha";
		String reverseString = "";

		//Approach 1
		for (int i = name.length() - 1; i >= 0; i--) {
		    reverseString += name.charAt(i);
		}

		System.out.println(reverseString);
		
		//Approach 2
		String reverseStr = new StringBuilder(name).reverse().toString();
		System.out.println(reverseStr);
	}

}
