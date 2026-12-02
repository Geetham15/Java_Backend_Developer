package com.example.java8.arrays;
//Exercise 21: Find the maximum difference between two elements
/*
 * Expected output:
	Maximum difference: 5
	Your task:
		1. Find the minimum element encountered so far.
		2. Calculate the difference between the current element and minimum.
		3. Keep track of the maximum difference.
 */
/*
 * 	Time complexity: O(n) — one traversal.
	Space complexity: O(1) — only two additional variables.
	Problem-solving pattern: Single-pass array traversal.
 */
public class FindMaximumDifferenceBetweenTwoElements21 {

	public static void main(String[] args) {
		int[] numbers = {7, 1, 5, 3, 6, 4};
		
		int min = numbers[0];
		int maxDifference = 0;
		
		//Traverse the array
		for(int i=1; i<numbers.length;i++) {
			//calculate the difference
			int difference = numbers[i] - min;
			System.out.println(difference);
			
			//Find maxDifference
			if(difference > maxDifference) {
				//update maxDifference
				maxDifference = difference;
			}
			//Find minimum number in an array
			if(numbers[i] < min) {
				//update min
				min = numbers[i];
			}
		}
		System.out.println("Minimum Number: " + min);
		System.out.println("Maximum difference: "+ maxDifference);

	}

}
