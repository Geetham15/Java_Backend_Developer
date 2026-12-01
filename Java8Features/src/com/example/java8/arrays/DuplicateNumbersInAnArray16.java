package com.example.java8.arrays;

import java.util.HashSet;
import java.util.Set;

//Exercise 16: Find duplicate numbers in an array
/* Expected output
Duplicate numbers:
20
10
*/
public class DuplicateNumbersInAnArray16 {

	public static void main(String[] args) {

		int[] numbers = {10, 20, 30, 20, 40, 10, 50};
		
		//Approach 1
		Set<Integer> duplicateNumbers = new HashSet<>();
		
		for(int i=0;i<numbers.length;i++) {
			for(int j=i+1; j<numbers.length;j++) {
				
				if(numbers[i] == numbers[j]) {
					duplicateNumbers.add(numbers[i]);
					continue;
				}
			}
		}
		System.out.println("Duplicate numbers: ");
		duplicateNumbers.forEach(System.out::println);
		
		//Approach 2 : More efficient
		
		Set<Integer> seen = new HashSet<>();
		Set<Integer> duplicates = new HashSet<>();
		
		for(int num : numbers) {
			if(!seen.add(num)) { //returns false, if number already exists
				duplicates.add(num);
			}
		}
	}

}
