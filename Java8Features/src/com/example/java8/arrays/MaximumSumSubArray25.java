package com.example.java8.arrays;
//Exercise 25 – Maximum sum subarray (Kadane's Algorithm)
//Dynamic Programming
/* 
 * At each element, should you:
	1. Add the current number to the previous currentSum?
	2. Or start a new subarray from the current number?
 */
public class MaximumSumSubArray25 {

	public static void main(String[] args) {
		int[] numbers = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
		//Expected output: Maximum subarray sum: 6
		//int[] numbers = {-8, -3, -6, -2, -5, -4};
		int currentSum = numbers[0];
		int maxSum = numbers[0];
		
		/*For every number, we have two choices:
			1. Start a new subarray from the current number.
			2. Add the current number to the previous subarray.
		*/
		//loop start from 2nd position
		for(int i = 1; i < numbers.length; i++) {
			
			//Step 1: Calculate currentSum
			currentSum = Math.max(numbers[i], currentSum + numbers[i]); //max(-2, (-2+1))
			//Step 2: Update maxSum
			maxSum = Math.max(maxSum, currentSum); //max(-2, -1)
		}
		System.out.println("Maximum subarray sum: " + maxSum);
	}
/*
 * Number	Currentsum	Maximumsum
	1		1				1
	-3		-2				1
	4		4				4
	-1		3				4
	2		5				5
	1		6				6
	-5		1				6
	4		5				6
Important concepts
- Algorithm: Kadane's Algorithm
- Time complexity: O(n)
- Space complexity: O(1)
- Pattern: Dynamic Programming

Why is this Dynamic Programming?

Because we use the result of the previous position (currentSum) to calculate the best result at the current position.

3. Interview follow-up question
What happens if all numbers are negative?

For example:
int[] numbers = {-8, -3, -6, -2, -5, -4};


What will be the maximum subarray sum?

Think about why initializing both variables with numbers[0] is important instead of initializing them to zero.
 */
}
