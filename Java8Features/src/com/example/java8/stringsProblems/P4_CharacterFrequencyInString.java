package com.example.java8.stringsProblems;

import java.util.HashMap;
import java.util.Map;

//Exercise 4: Character frequency in a String
public class P4_CharacterFrequencyInString {

	public static void main(String[] args) {
		String name = "programming";
		
		Map<Character, Integer> frequency = new HashMap<>();
		
		char[] characters = name.toCharArray();
		
		for (char ch: characters) {
			frequency.put(ch, frequency.getOrDefault(ch, 0)+1);
		}
		
		System.out.println(frequency);
		
		//find duplicate characters in a string
		frequency.entrySet().stream().filter(entrySet->entrySet.getValue()>1)
		.forEach(entry -> System.out.println(entry.getKey() + ":" + entry.getValue()));
			

	}

}
