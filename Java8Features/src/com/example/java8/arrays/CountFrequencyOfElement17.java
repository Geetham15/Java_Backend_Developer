package com.example.java8.arrays;

import java.util.HashMap;
import java.util.Map;

//Exercise 17: Count the frequency of each element
/*
 * output:
 * 	10 occurs 3 times
	20 occurs 2 times
	30 occurs 1 time
	40 occurs 1 time
 */
public class CountFrequencyOfElement17 {

	public static void main(String[] args) {
		
		int[] numbers = {10, 20, 10, 30, 20, 10, 40};

		Map<Integer, Integer> frequency = new HashMap<>();
		
		for(int num : numbers) {
			frequency.put(num, frequency.getOrDefault(num , 0) + 1);
		}
		
		frequency.entrySet().stream()
		.forEach(entry -> System.out.println(entry.getKey() + " occurs " + entry.getValue()));
		System.out.println("-------------------");
		//simplified way to print map
		frequency.forEach((key, value) -> System.out.println(key + " occurs " + value));
				
	}

}
