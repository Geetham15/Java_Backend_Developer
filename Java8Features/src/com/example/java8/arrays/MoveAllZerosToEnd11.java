package com.example.java8.arrays;

import java.util.Arrays;

//Exercise 11: Move all zeros to the end
//Two-pass array manipulation, in-place modification, and O(n) time complexity.
public class MoveAllZerosToEnd11 {

	public static void main(String[] args) {
		int[] numbers = { 0, 10, 0, 20, 30, 0, 40 };
		// ouput: 10 20 30 40 0 0 0
		int index = 0;
		
		// Move non-zero elements to the beginning
		for (int i = 0; i < numbers.length; i++) {

			if (numbers[i] != 0) { // find all non-zero elements
				numbers[index] = numbers[i]; //copy non zero elements 
				index++;
			}

		} // [10, 20, 30, 40, 30, 0, 40]
		// Fill remaining positions with zero

		for (int i = index; i < numbers.length; i++) {
			numbers[i] = 0;
		}

		System.out.println(Arrays.toString(numbers));
	}

}
