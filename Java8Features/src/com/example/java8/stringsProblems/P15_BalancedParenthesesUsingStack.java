package com.example.java8.stringsProblems;

import java.util.Stack;

//Exercise 15: Balanced Parentheses using Stack.
public class P15_BalancedParenthesesUsingStack {

	public static void main(String[] args) {

		//String value = "(()())";
		String value = "(()";

		Stack<Character> stack = new Stack<>();

		boolean isBalanced = true;

		for (int i = 0; i < value.length(); i++) {

			char ch = value.charAt(i);

			if (ch == '(') {
				// Push opening bracket
				stack.push(ch);
			} else if (ch == ')') {
				
				// Check whether the Stack is empty
				if (stack.isEmpty()) {
					isBalanced = false;
				} else {
					stack.pop();
				}
			}
		}
		if (isBalanced && stack.isEmpty()) {
			System.out.println("parentheses are balanced");
		} else {
			System.out.println("parentheses are not balanced");
		}
	}
}
