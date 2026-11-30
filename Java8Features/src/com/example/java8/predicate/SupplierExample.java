package com.example.java8.predicate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Optional;
import java.util.Random;
import java.util.function.Supplier;

public class SupplierExample {
	
	public static String getDefaultName() {
	    System.out.println("Creating default name");
	    return "Unknown";
	}
	

	public static void main(String[] args) {
		Supplier<Integer> employeeId = () -> new Random().nextInt(1000);
		System.out.println(employeeId.get());
		System.out.println(employeeId.get());
		System.out.println(employeeId.get());
		
		//Supplier with LocalDate
		Supplier<LocalDate> currentDate = () -> LocalDate.now();
		System.out.println(currentDate.get());
		//Supplier with LocalTime
		Supplier<LocalTime> currentTime = () -> LocalTime.now();
		System.out.println(currentTime.get());
		//Supplier with LocalDAte and Time
		Supplier<LocalDateTime> currentDateTime = () -> LocalDateTime.now();
		System.out.println(currentDateTime.get());
		Supplier<LocalDateTime> employeeCreatedTime = () -> LocalDateTime.now();

		LocalDateTime createdTime = employeeCreatedTime.get();

		System.out.println("Employee created at: " + createdTime);
		
		//Supplier with Optional.orElseGet()
		Optional<String> name = Optional.of("Geetha");
		String result = name.orElse("Unknown");
		System.out.println(result);
		
		Optional<String> name1 = Optional.of("Geetha");
		String result1 = name1.orElseGet(
		        () -> "Unknown"
		);
		System.out.println(result1);
		
		//orElseGet // getDefaultName() executes before orElse() receives its argument
		Optional<String> oname = Optional.of("Geetha");
		String oresult = oname.orElse(getDefaultName());
		System.out.println(oresult);
		//output is: 
		//Creating default name
		//Geetha
		
		Optional<String> egname = Optional.of("Geetha");

		String egresult = egname.orElseGet(
		        () -> getDefaultName()
		);

		System.out.println(egresult);
		/*
		 * orElse() eagerly evaluates the default argument, whereas 
		 * orElseGet() lazily evaluates the default value using a Supplier when the Optional is empty.
		 */
	}
}
