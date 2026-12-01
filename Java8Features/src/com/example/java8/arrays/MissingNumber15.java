package com.example.java8.arrays;
//Exercise 15: Find the missing number
//Expected output: Missing number: 3
/*
Hint: Use the mathematical formula.

Sum of numbers from 1 to n:

Sum = n(n+1)/2

Your steps:
1. Calculate the expected sum for numbers 1 to 6.
2. Calculate the actual sum of the array.
3. Subtract actual sum from expected sum.
 */
public class MissingNumber15 {

	public static void main(String[] args) {
		
		int[] numbers = {1, 2, 4, 5, 6};
		int n=6;
		int expectedSum = n*(n+1)/2;
		int actualSum = 0;
		for(int i=0; i<numbers.length;i++) {
			actualSum += numbers[i];
		}
		
		int missingNumber = expectedSum - actualSum;
		System.out.println("Missing number: "+ missingNumber);

	}

}
/*
 * Interview concepts:
- Mathematical formula
- Array traversal
- Time complexity: O(n)
- Extra space complexity: O(1)
Note: This formula assumes exactly one missing number, with no duplicates, from the range 1 to n.
*/
