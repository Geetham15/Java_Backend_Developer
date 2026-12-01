package com.example.java8.arrays;

import java.util.Arrays;

//Exercise 8: Sort in descending order
public class SortAnArrayDesc8 {

	public static void main(String[] args) {
		
		int[] numbers = {50, 10, 40, 20, 30};
		
		for(int i=0; i<numbers.length -1; i++) { // outer loop i selects current element
			
			for(int j= i+1; j<numbers.length; j++) { // inner loop j compares it with all elements after that
				
				if(numbers[i]<numbers[j]) { // if current element is small than next element, swap them 
					int temp = numbers[i];
					numbers[i] = numbers[j];
					numbers[j] = temp;
				}
			}
		}
		System.out.println(Arrays.toString(numbers));
	}

}
