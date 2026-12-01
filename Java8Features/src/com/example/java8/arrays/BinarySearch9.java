package com.example.java8.arrays;
/*
 * Binary Search repeatedly divides the search area into half.
		1. Find the middle index.
		2. If the middle element equals the search number, return its index.
		3. If the search number is greater than the middle element, search the right half.
		4. Otherwise, search the left half.
   Remember: Binary Search requires a sorted array.
	Binary Search is faster for large sorted arrays because it eliminates 
		half the remaining search space in every iteration.
	Time Complexity O(log n)
 */
public class BinarySearch9 {

	public static void main(String[] args) {

		int[] numbers = {10, 20, 30, 40, 50, 60, 70};
		int searchNumber = 50;
		
		//output: Number found at index: 4
		int left = 0;
		int right = numbers.length - 1;
		boolean found = false;
		
		while(left <= right) { //Binary search loop condition
			
			int middle = (left + right) / 2;
			
			if(searchNumber == numbers[middle]) {
				System.out.println("NUmber found at index: " + middle); 
				found = true;
				break;
			}else if(searchNumber > numbers[middle]) {
				left = middle + 1;
			}else {
				right = middle - 1;
			}
		}
		if(!found) {
			System.out.println("Number not found");
		}
		
	}

}
