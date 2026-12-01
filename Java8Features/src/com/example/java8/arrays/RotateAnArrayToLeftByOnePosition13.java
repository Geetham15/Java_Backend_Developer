package com.example.java8.arrays;

import java.util.Arrays;

//Exercise 13: Rotate an array to the left by one position
/**
 * Hint:
1. Save the first element in a temporary variable.
2. Shift elements one position to the left.
3. Place the saved element at the last index.
 */
/*
 * Time complexity: O(n) Extra space complexity: O(1)
In-place array manipulation. Temporary variable usage.
 */
public class RotateAnArrayToLeftByOnePosition13 {

	public static void main(String[] args) {
		int[] numbers = {10, 20, 30, 40, 50};
		
		int first = numbers[0];

		for(int i=0; i<numbers.length-1; i++) {
			numbers[i] = numbers[i+1];
			
		}
		numbers[numbers.length-1] = first;
		System.out.println(Arrays.toString(numbers)); //[20, 30, 40, 50, 10]
	}

}
