package com.example.java8.arrays;
//Exercise 3: Calculate the average of array elements
public class AverageofArrayElement3 {

	public static void main(String[] args) {
		
		int[] numbers = {10, 20, 30, 40, 50};
		
		//Initialize a variable sum to zero
		int sum = 0;
		//Traverse the array using a for loop
		for(int i=0 ; i<numbers.length; i++) {
			//Add each element to sum
			sum += numbers[i];
		}
		//Calculate the average
		double average = (double)sum / numbers.length;
		
		System.out.println("Total: " +sum);
		System.out.println("Average: "+ average);
	}

}
