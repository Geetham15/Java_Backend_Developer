package com.example.java8.strings;
//StringBuilder is mutable
//Mutable means we can modify the same object without creating a new String object for every change.
public class L7_StringBuildsVsStringBuffer {

	public static void main(String[] args) {
		//StringBuilder
		StringBuilder builder = new StringBuilder("Java");
		builder.append(" Backend"); //adds content
		System.out.println(builder); //Java Backend
		//StringBuilder methods
		//append(), insert(), delete(), reverse(), toString()
		
		//insert() - Inserts content at a specified position
		StringBuilder sb = new StringBuilder("Java Developer");
		sb.insert(5, "Backend ");
		System.out.println(sb); //Java Backend Developer
		
		//delete() – Deletes characters between two indexes
		//Remember: the starting index is included, but the ending index is excluded.
		StringBuilder sb1 = new StringBuilder("Java Backend Developer");
		sb1.delete(5, 13); //"Backend "
		System.out.println(sb1); //Java Developer
		
		//reverse() – Reverses the characters
		StringBuilder sb2 = new StringBuilder("Java");
		sb2.reverse();
		System.out.println(sb2); //avaJ
		
		//toString() – Converts StringBuilder into String
		StringBuilder sb3 = new StringBuilder("Java");
		String result = sb3.toString();
		System.out.println(result);//Java This is useful when you need to return a String from a method.
		
		/*
		 * StringBuilder vs StringBuffer
			Both are mutable classes.

			The main difference is thread safety.
			Feature			StringBuilder	StringBuffer
			Mutable			Yes					Yes
			Thread-safe		No					Yes
			Synchronization	No					Yes
			Performance		Generally faster	Generally slower
			Introduced		Java 5				Java 1.0
			
			Interview explanation:
			- StringBuilder is not synchronized, so it is generally faster in single-threaded situations.
			- StringBuffer is synchronized, making its individual methods thread-safe when accessed by multiple threads.
			- In most ordinary application code, StringBuilder is preferred when thread safety is not required.
			Note: StringBuffer synchronization does not automatically make a sequence of multiple operations atomic.
		 */
	}

}
