package com.example.java8.arrays;
//Exercise 6: Find the second-largest distinct number in an array
//Expected output: Second largest number: 60
public class SecondLargestDistinctNumber6 {

	public static void main(String[] args) {
		
		int[] numbers = {10, 45, 20, 80, 60, 80};
		
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		
		for(int i=0; i<numbers.length; i++) {
			
			if(numbers[i]>largest) {
				secondLargest = largest;
				largest = numbers[i];
			} else if(numbers[i]<largest && numbers[i] > secondLargest) {
				secondLargest = numbers[i];
			}
		}
		
		if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("No second-largest distinct number found");
        } else {
            System.out.println("Second largest number: " + secondLargest);
        }
	}
	/**
Time Complexity : O(n) - one traversal
Space Complexity: O(1) - only two variables
Duplicate largest values are ignored
No sorting is required
**/
}
