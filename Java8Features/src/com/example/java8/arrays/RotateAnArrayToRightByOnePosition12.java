package com.example.java8.arrays;

import java.util.Arrays;

//Exercise 12: Rotate an array to the right by one position without creating another array
//Array rotation, in-place modification, O(n) time and O(1) extra space.

/**
Hint:
1. Store the last element in a temporary variable.
2. Shift all other elements one position to the right, starting from the end.
3. Put the temporary value at index 0.
**/
public class RotateAnArrayToRightByOnePosition12 {

	public static void main(String[] args) {
		int[] numbers = {10, 20, 30, 40, 50};
		
		//store last element in temporary variable		
		int last = numbers[numbers.length-1];
		
		for(int i=numbers.length - 1; i>0; i--) {
			//Move each previous element one position to right
			numbers[i]= numbers[i - 1];			
		}
		//store the last position value to the first position in the array.
		numbers[0] = last;
		System.out.println(Arrays.toString(numbers)); //[50, 10, 20, 30, 40]

	}

}

/*
Shift from right to left
10  20  30  40  40
10  20  30  30  40
10  20  20  30  40
10  10  20  30  40
*/