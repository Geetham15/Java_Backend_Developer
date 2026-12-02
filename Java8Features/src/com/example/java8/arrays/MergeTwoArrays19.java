package com.example.java8.arrays;

import java.util.Arrays;

//Exercise 19: Merge two arrays
//Expected output: [10, 20, 30, 40, 50, 60]
/*
 * Hints:
	1. Create a new array with size arr1.length + arr2.length.
	2. Copy all elements from arr1.
	3. Copy all elements from arr2 into the remaining positions.
	4. Print the merged array using Arrays.toString().
 */
public class MergeTwoArrays19 {

	public static void main(String[] args) {
		
		int[] arr1 = {10, 20, 30};
		int[] arr2 = {40, 50, 60};

		//Approach 1 (Using loops - recommended for this exercise)
		int[] arr3 = new int[arr1.length + arr2.length];
		
		//copy all elements from arr1
		for(int i=0; i<arr1.length;i++) {
			arr3[i] = arr1[i];
		}
		//copy all elements from arr2
		for(int i=0; i<arr2.length; i++) {
			arr3[arr1.length + i] = arr2[i];
		}
		//Print merged array
		System.out.println(Arrays.toString(arr3));
		
		/*
		 * 	Array creation and copying
			Index calculations
			Time complexity: O(n + m)
			Extra space complexity: O(n + m)
		 */
		
		//Approach 2 - using java build in method for copying array elements
		//System.arraycopy(source, sourcePosition, destination, destinationPosition, length)
		int[] arr4 = new int[arr1.length + arr2.length];

		System.arraycopy(arr1, 0, arr4, 0, arr1.length);

		System.arraycopy(arr2, 0, arr4, arr1.length, arr2.length);
		
		System.out.println(Arrays.toString(arr4));
		
		
		
	}

}
