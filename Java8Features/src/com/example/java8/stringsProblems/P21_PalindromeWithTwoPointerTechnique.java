package com.example.java8.stringsProblems;
//The two-pointer approach is more space-efficient because it doesn't create another String.
public class P21_PalindromeWithTwoPointerTechnique {

	public static void main(String[] args) {
		
		//String name = "MADAM";
		String name = "Java";
		int left = 0;
		int right = name.length() - 1;
		
		boolean isPalindrome = false;
		
		while(left < right) {
			if(name.charAt(left) == name.charAt(right)) {
				isPalindrome = true;
				left++;
				right--;				
			}else {
				isPalindrome = false;
				break;
			}
		}
		if(isPalindrome) {
			System.out.println(name + " is a Palindrome");
		}else {
			System.out.println(name + " is not a Palindrome");
		}

	}

}
