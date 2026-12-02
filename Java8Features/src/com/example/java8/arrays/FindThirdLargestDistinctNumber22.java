package com.example.java8.arrays;
//Exercise 22 – Find the third-largest distinct number
//Expected output: Third largest number: 50
/*
 * 	Rules:
		- Do not sort the array.
		- Consider only distinct numbers.
		- Try to solve it using a single loop.
 * 
 * 	int largest = Integer.MIN_VALUE;
	int secondLargest = Integer.MIN_VALUE;
	int thirdLargest = Integer.MIN_VALUE;
 */
public class FindThirdLargestDistinctNumber22 {

	public static void main(String[] args) {
		
		int[] numbers = {10, 40, 20, 80, 60, 80, 50};
		
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		int thirdLargest = Integer.MIN_VALUE;
		
		for(int i=0; i<numbers.length;i++) {
			
			if(numbers[i]>largest) {
				thirdLargest = secondLargest;
				secondLargest = largest;
				largest = numbers[i];
			} else if(numbers[i] < largest && numbers[i] > secondLargest) {
				thirdLargest = secondLargest;
				secondLargest = numbers[i];
			} else if(numbers[i] < secondLargest && numbers[i] > thirdLargest) {				
				thirdLargest = numbers[i];
			}
		}
		System.out.println("Third largest number: " + thirdLargest);
	}

}
//When finding the Nth-largest distinct number, always handle duplicates carefully
/*
 * Can you explain why we use numbers[i] < largest in the second condition rather than numbers[i] <= largest?
 * 
 * If numbers[i] == largest, it means we have encountered a duplicate of the largest number.
 * We must not treat that duplicate as the second-largest number because we are looking for distinct values.
*/
