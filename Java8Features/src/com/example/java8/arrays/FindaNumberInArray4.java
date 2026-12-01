package com.example.java8.arrays;
//Exercise 4: Find a number in an array (Linear Search)
public class FindaNumberInArray4 {

	public static void main(String[] args) {
		int[] numbers = {10, 25, 30, 45, 50, 65};
		int searchNumber = 45;
		
		boolean found = false;
		for(int i=0 ; i<numbers.length; i++) {
			if(searchNumber == numbers[i]) {
				found = true;
				System.out.println( numbers[i] + " found at index " + i);
				break;
			}
		}
		if(!found) {
			System.out.println("Number not found");
		}

	}

}
