package com.example.java8.arrays;

import java.util.Arrays;

//Exercise 5: Reverse an array
//Expected output
//Reversed array: [50, 40, 30, 20, 10]
public class ReverseAnArray5 {

	/*
	 * Two pointers technique
	 * We use two indexes:
	 * start points to the first element
	 * end points to the last element
	 * Swap those elements, then move both pointers towards the centre
	 */
	//in-place operation - It modifies the original array without creating another array.
	public static void main(String[] args) {
		
		int[] numbers = {10, 20, 30, 40, 50};
		
		int start = 0;
		int end = numbers.length - 1;
		
		while(start < end) {
			//swapping the first and last element
			int temp = numbers[start];
			numbers[start] = numbers[end];
			numbers[end] = temp;
			//move pointers towards the center
			start++;
			end--;
		}
		System.out.println("Reversed array: " + Arrays.toString(numbers));
	}

}

//Time Complexity - O(n), because we process approximately half the array
//Space complexity - O(1), because we use only one temporary variable.
