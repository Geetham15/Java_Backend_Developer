package com.example.java8.arrays;
//Exercise 2: Find the largest number in the array
public class LargestNumber2 {

	public static void main(String[] args) {
		
		int[] numbers = {25, 80, 15, 95, 40, 60};
		
		int largest = numbers[0];
		for(int i=1; i<numbers.length; i++) {
			if(numbers[i]>largest) {
				largest = numbers[i];
			}
		}
		System.out.println("Largest number: " + largest);
	}

}
