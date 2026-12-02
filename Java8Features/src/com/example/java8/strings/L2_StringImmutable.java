package com.example.java8.strings;
//Immutable means an object cannot be changed after it is created.
public class L2_StringImmutable {

	public static void main(String[] args) {
		String name= "Java";
		name.concat("Programming");
		System.out.println(name); //Java
		
		//Because String is immutable. The concat() method creates a new String 
		//rather than modifying the original one.
		//To retain new value
		name = name.concat("Programming");
		System.out.println(name);
		//Notice that the variable name now refers to a new String object.
		//The original String object was not modified.
		
		String employeeName = "Geetha";

		employeeName.concat(" Muniswamy");

		System.out.println(employeeName); //Geetha

		employeeName = employeeName.concat(" Muniswamy");

		System.out.println(employeeName); //Geetha Muniswamy
		
	}

}
