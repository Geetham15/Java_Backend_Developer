package com.example.java8.stringsProblems;

import java.util.LinkedHashMap;
import java.util.Map;

//Exercise 6: Find the first non-repeated character
public class P6_FindFirstNonRepeatedCharacter {

	public static void main(String[] args) {
		
		//String name= "programming";
		String name = "swiss";
		
		Map<Character, Integer> frequency = new LinkedHashMap<>(); // maintains insertion order

		for(int i = 0; i < name.length(); i++) {
			char ch = name.charAt(i);
			frequency.put(name.charAt(i), frequency.getOrDefault(ch, 0)+1);
		}
		System.out.println(frequency);
		
		//Find first non-repeated character
		for(Map.Entry<Character, Integer> entry : frequency.entrySet()) {
			if(entry.getValue() == 1) {
				System.out.println("First non-repeated character: " + entry.getKey());
				break;
			}
		}
	}

}
