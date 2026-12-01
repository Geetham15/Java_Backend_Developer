package com.example.java8.arrays;

import java.util.Arrays;

//Exercise 11: Remove duplicates from an array
public class RemoveDuplicatesFromArray10 {

	public static void main(String[] args) {

		int[] numbers = { 10, 20, 10, 30, 20, 40, 50 };
		// Expected output : 10 20 30 40 50

		// Create second array to store unique elements
		int[] uniqueNumbers = new int[numbers.length]; // stores only distinct numbers
		int count = 0; // tracks how many unique numbers have been added

		for (int i = 0; i < numbers.length; i++) {
			boolean exists = false;
			
			for(int j=0 ; j<count; j++) {
				if(numbers[i] == uniqueNumbers[j]) {
					exists = true;
					break;
				}
			}

			if (!exists) {
				uniqueNumbers[count] = numbers[i];
				count++;
			}
		}
		
		//count position contains valid unique numbers. the remaining position contain default values zero
		for (int i = 0; i < count; i++) {
		    System.out.print(uniqueNumbers[i] + " ");
		}

		//System.out.println(Arrays.toString(uniqueNumbers));

	}

}
