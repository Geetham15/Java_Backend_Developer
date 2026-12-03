package com.example.java8.stringsProblems;
//Exercise 12: Check whether a String contains only digits
//Hint: Use Character.isDigit()
public class P12_CheckWhetherAStringContainsOnlyDigits {

	public static void main(String[] args) {

		String value = "123456";
		//String value = ""; //This consider as a string
		//Expected output: String contains only digits
		
		//String value = "123abc";
		//Expected output: String does not contains only digits
		boolean isDigit = true;
		
		for(int i = 0; i < value.length(); i++) {
			char ch = value.charAt(i);
			if(!Character.isDigit(ch)) {			
				isDigit = false;
				break;
			}
		}
		if(isDigit && !value.isEmpty()) {
			System.out.println("String contains only digits");
		}else {
		    System.out.println("String does not contain only digits");
		}
	}

}
