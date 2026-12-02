package com.example.java8.strings;

public class L1_StringCreation {

	public static void main(String[] args) {

		//Create Strings
		//1. Using String literals
		// Both variables referes to the same String object in the String Pool
		String name1 = "Employee";
        String name2 = "Employee";
        /*
         * String Pool
         * Java checks whether "Employee" already exists in the String Pool.
			- If it exists, Java reuses that object.
			- If it doesn't exist, Java creates it in the pool.
			This helps Java save memory by reusing String literals.
         */

        //2. Using new keyword
        // Java explicitly creates a string objects on the heap
        //Even though the text is the same, name3 and name4 refer to different objects.
        String name3 = new String("Employee");
        String name4 = new String("Employee");

        System.out.println(name1 == name2); // true //same pooled object
        System.out.println(name3 == name4); // false //Different objects
        System.out.println(name1.equals(name3)); //true //same string content
        
        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java");

        s3 = s3.intern();

        System.out.println(s1 == s2);
        System.out.println(s1 == s3);
        

	}

}
