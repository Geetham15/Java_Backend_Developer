package com.example.java8.arrays;

import java.util.Arrays;

//Exercise 7: Sort an array in ascending order without using Arrays.sort()
//Expected output: 10 20 30 40 50
public class SortAnArray7 {

	public static void main(String[] args) {
		
		int[] numbers = {50, 10, 40, 20, 30};
		
		for(int i=0; i < numbers.length-1; i++) { //outer loop (i) selects current element
			
			for(int j=i+1; j<numbers.length ; j++) { //inner loop (j) compares it with all elements after it. 
				
				//if current element is greater, swap them
				if(numbers[i]>numbers[j]) {
					int temp = numbers[i];
					numbers[i] = numbers[j];
					numbers[j] = temp;
				}
			}
		}
		System.out.println(Arrays.toString(numbers));
	}

}

//Time Complexity : O(n^2)