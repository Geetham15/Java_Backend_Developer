package com.example.java8.strings;

public class L3_StringPool {

	public static void main(String[] args) {
		
		String s1 = "Spring";
		String s2 = "Spring";
		String s3 = new String("Spring");
		String s4 = s3.intern();
		
		//String Pool - s1 s2 s4
		//Heap - s3
		//The intern() method returns the pooled reference for the same String content, if one exists.
		
		

		System.out.println(s1 == s2); // true - Both refer to the same pooled object
		System.out.println(s1 == s3); //false -	s1 refers to the pooled object; s3 refers to a separate heap object.
		System.out.println(s1 == s4); //true - intern() returns the pooled reference.
		System.out.println(s3.equals(s4)); //true -Both contain "Spring".
		
	}

}
