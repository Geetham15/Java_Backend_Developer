package com.example.java8.arrays;

import java.util.Arrays;
//Two pass approach 
//Exercise 24 – Move all negative numbers to the beginning
public class MoveAllNegativeNumbersToBeginning24 {

	public static void main(String[] args) {
		int[] numbers = {10, -5, 20, -8, 30, -2, 15};
		
		int[] arr = new int[numbers.length];
		int index=0;
		//First pass: negative numbers
		for(int i=0; i<numbers.length; i++) {
			if(numbers[i] < 0) {
				arr[index] = numbers[i];
				index++;
			}
		}
		//Second pass: non-negative numbers
		//Copy all non-negative numbers into the remaining positions
		for(int i=0; i<numbers.length;i++) {
			if(numbers[i] >= 0) { // this condition helps to retain the value 0  as well
				arr[index] = numbers[i];
				index++;
			}
		}
		System.out.println(Arrays.toString(arr)); //[-5, -8, -2, 10, 20, 30, 15]
		//preserving the original order of both negative and non negative numbers.
	}
	/*
	 * Complexity:
		- Time: O(n) — two traversals.
		- Space: O(n) — extra array.
	 */

}
