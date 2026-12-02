package com.example.java8.arrays;

import java.util.Arrays;

//Exercise 23: Rotate an array by K positions.
//Hint:
//formula: rotated[(i+k)%numbers.length] = numbers[i];
public class RotaeArrayByKPosition23 {

	public static void main(String[] args) {
		//Problem: Rotate an array to the right by 2 positions
		int[] numbers = {10, 20, 30, 40, 50};
		int k = 2;

		//Expected output: [40, 50, 10, 20, 30]
		
		//create temporary array
		int[] rotated = new int[numbers.length];
		
		for(int i = 0; i < numbers.length; i++) {
			//Calculate new index and place the element in the rotated array
			rotated[(i+k)%numbers.length] = numbers[i];
		}
		System.out.println(Arrays.toString(rotated));
	}

	/*
	 * Index calculation

		Original index (i)	Value	New index (i + k) % 5
		0					10			2
		1					20			3
		2					30			4
		3					40			0
		4					50			1
*/
	//improvements
	/*What if k is greater than the array length?
	 * 
	 * k = k % numbers.length;
	 * For an array of length 5, rotating 7 positions is equivalent to rotating 2 positions.

		Also, this solution has:
		- Time complexity: O(n)
		- Space complexity: O(n), because of the temporary array.
	 * 
	 */
}
