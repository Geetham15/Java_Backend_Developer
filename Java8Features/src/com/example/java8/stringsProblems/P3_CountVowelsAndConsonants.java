package com.example.java8.stringsProblems;
//Exercise 3: Count vowels and consonants
public class P3_CountVowelsAndConsonants {

	public static void main(String[] args) {
		//String name = "Geetha";
		String name = "Geetha123";
		/*
		 * 	Vowels: 3
			Consonants: 3
		 */
		int vowelsCount = 0;
		int consonantsCount = 0;
		
		for(int i = 0; i < name.length(); i++) {
			
			char c = Character.toLowerCase(name.charAt(i)); //get each character and convert to lowercase
			
			if(Character.isLetter(c)) { // ignores space, digits and special characters
				
				if("aeiou".indexOf(c)!=-1) { //indexOf returns position if true and -1 if not found
					vowelsCount++;
				}else {
					consonantsCount++;
				}
			}
			
		}
		System.out.println("Vowels : " + vowelsCount);
		System.out.println("Consonants: " + consonantsCount);

	}

}
