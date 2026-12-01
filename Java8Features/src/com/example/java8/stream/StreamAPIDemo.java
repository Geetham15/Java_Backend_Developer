package com.example.java8.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.example.java8.model.Employee;

// Stream allow us to process collection of data in a clean and functional style
public class StreamAPIDemo {

	public static void main(String[] args) {
		
		List<Employee> employees = Arrays.asList(
			    new Employee(1, "John", "IT", 85000),
			    new Employee(2, "David", "IT", 85000),
			    new Employee(3, "Mary", "HR", 55000),
			    new Employee(4, "Peter", "Finance", 90000),
			    new Employee(5, "Alex", "HR", 45000)
			);
		
		//Create Streams
		
		//1- Using a Collection
		employees.stream();
		//2. Using Srream.of()
		Stream<String> names = Stream.of("John", "David", "Mary");
		names.forEach(System.out::println);
		//3. Using Arrays.stream()
		String[] snames = {"John", "David", "Mary"};
		Arrays.stream(snames).forEach(System.out::println);
		//4. Using Stream.empty()
		Stream<String> enames = Stream.empty();
		//5. Using Stream.generate()
		Stream<String> sgnames = Stream.generate(() -> "Employee")
			    .limit(3);

		sgnames.forEach(System.out::println);
	
		// Intermediate operations
		// transform or filter the stream
		// Ex - filter(), map(), flatMap(), sorted(), distinct(), limit(), skip()
		
		//Teminal operation - produce a result or perform action
		//Ex: forEach(), collect(), toList(), reduce(), count(), findFirst(), findAny(), anyMatch()
		/*
		 * Intermediate		Terminal
		 * filter()			forEach()
		 * map()			collect()
		 * flatMap()		count()
		 * sorted()			reduce()
		 * distinct()		findFirst()
		 */
		
		//Lazy Evaluation
		// Java Streams use lazy evaluation. It means intermediate operations
		// are not executed until a terminal operation is invoked.
		//It avoid unnecessary processing and allows operations to be optimized. 
		
		//Find employees with salary greater than 60,000
		employees.stream().filter(emp -> emp.getSalary()>60000).forEach(System.out::println);
		//Find employees belonging to IT
		employees.stream().filter(emp->emp.getDepartment().equals("IT")).forEach(System.out::println);
		//Multiple condition
		//Find IT employees whose salary is greater than 75,000.
		employees.stream().filter(emp-> emp.getDepartment().equals("IT") && emp.getSalary()>75000)
		.forEach(System.out::println);
		
		//map() - transforming data
		// It transform each element into another value
		
		//Extract Employee names
		employees.stream().map(Employee::getName).forEach(System.out::println);
		// Stream<Employee> --> transformed to Steam<String>
		
		//Calculate a 10% salary increment
		employees.stream().map(emp->emp.getSalary() * 1.10).forEach(System.out::println);
		
		//Combine filter & map
		//Find IT employees earning more than 60,000 and display their names in uppercase.
		employees.stream()
		.filter(emp -> emp.getDepartment().equals("IT") && emp.getSalary()>60000)
		.map(Employee::getName)
		.map(String::toUpperCase)
		.forEach(System.out::println);
	
		//Extract all employee names and convert them to uppercase.
		employees.stream().map(Employee::getName)
		.map(String::toUpperCase).forEach(System.out::println);
	
		//Find employees in the HR department earning less than 60,000 and print only their names.
		employees.stream().filter(emp -> emp.getDepartment().equals("HR") && emp.getSalary() < 60000)
		.map(Employee::getName)
		.forEach(System.out::println);
		
		//flatMap() - transforms each element into a stream and then flattens the resulting Streams into one stream
		List<List<String>> departments = Arrays.asList(
				Arrays.asList("John","David"),
				Arrays.asList("Mary", "Alex"),
				Arrays.asList("Peter","Sam")
				);
		departments.stream().flatMap(department -> department.stream())
		.forEach(System.out::println);
	
	
		//flatMap() with Employee data
		List<List<String>> employeeSkills = Arrays.asList(
			    Arrays.asList("Java", "Spring Boot"),
			    Arrays.asList("Java", "SQL"),
			    Arrays.asList("Python", "SQL")
			);
		
		employeeSkills.stream()
	    .flatMap(skills -> skills.stream())
	    .distinct()
	    .forEach(System.out::println);
		
		List<List<String>> employeeNames = Arrays.asList(
			    Arrays.asList("John", "David"),
			    Arrays.asList("Mary", "Alex"),
			    Arrays.asList("Peter", "Sam")
			);
		employeeNames.stream().flatMap(employeeName -> employeeName.stream())
		.map(String::toUpperCase).forEach(System.out::println);
	
		//sorted() and distinct()
		List<Integer> numbers = Arrays.asList(50, 20, 10, 10, 40, 20, 30);
		numbers.stream().sorted().forEach(System.out::println);
		//Descending order
		numbers.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
		
		//sort employees based on salary
		employees.stream().sorted(Comparator.comparing(Employee::getSalary))
		.forEach(System.out::println);
		//descending order
		employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed())
		.forEach(System.out::println);
		
		//distinct() - removes duplicate elements from stream
		employees.stream().distinct().forEach(System.out::println);
		
		//find unique department names
		employees.stream().map(Employee::getDepartment)
		.distinct().forEach(System.out::println);
	
		//Sort employees by salary in descending order and print employee details.
		employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed())
		.forEach(System.out::println);
		
		//Extract employee department names and print only unique departments.
		employees.stream().map(Employee::getDepartment)
		.distinct().forEach(System.out::println);
		
		//Find the top three highest-paid employees using sorted(), limit() and forEach()
		employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed())
		.limit(3).forEach(System.out::println);
	
		//Extract employee names and store them in a List using collect(Collectors.toList())
		List<String> employeeName = employees.stream().map(Employee::getName)
		.collect(Collectors.toList());
		System.out.println(employeeName);
		
		//Find all employees earning more than 60,000 and store them in a List using toList()
		List<Employee> highEarners = employees.stream().filter(emp -> emp.getSalary()>60000)
		.toList(); //Unmodifiable stream list - used in java 16
		//.collect(Collectors.toCollection(ArrayList::new)) - when you need a modifiable list
		System.out.println(highEarners);
		
		//Calculate the total salary of all employees using reduce().
		double totalSalary = employees.stream().map(Employee::getSalary)
							.reduce(0.0, Double::sum);
		System.out.println(totalSalary);
	
	
		//Group employees by department
		Map<String,List<Employee>> empByDepartment = employees.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment));
		//empByDepartment.forEach(System.out::println);
	
		//Separate employees earning more than 60,000.
		Map<Boolean, List<Employee>> highEarnersAbove60K = employees.stream()
				.collect(Collectors.partitioningBy(
						emp -> emp.getSalary() > 60000));
		
		highEarnersAbove60K.forEach((isHighEarner, employeeList) -> {
		    System.out.println("High earner: " + isHighEarner);
		    employeeList.forEach(System.out::println);
		});
	
		//Counting
		long count = employees.stream().collect(Collectors.counting());
		System.out.println(count);
	
		long itEmployeeCount = employees.stream()
			    .filter(emp -> emp.getDepartment().equals("IT"))
			    .count();
		System.out.println(itEmployeeCount);
		//calculate the total salary of employees in the IT department.
		double itTotalSalary = employees.stream().filter(emp -> emp.getDepartment().equals("IT"))
				.collect(Collectors.summingDouble(Employee::getSalary));
		System.out.println(itTotalSalary);
	
		//calculate the average salary of IT employees
		double itaverageSalary = employees.stream()
				.filter(emp -> emp.getDepartment().equals("IT"))
				.collect(Collectors.averagingDouble(Employee::getSalary));
		System.out.println(itaverageSalary);
	
		//findFist()
		
		//find employee whose salary is greater than 80,000
		Optional<Employee> earnersAbove80K = employees.stream()
				.filter(emp -> emp.getSalary() > 80000)
				.findFirst();
		earnersAbove80K.ifPresent(System.out::println);
	
		//findAny()
		/*
		 * Write code to find any employee belonging to the HR department using findAny().

			Store the result in Optional<Employee> and print it using ifPresent().
		 */
		 
		Optional<Employee> hrEmployee = employees.stream()
				.filter(emp -> emp.getDepartment().equals("HR"))
				.findAny();
		hrEmployee.ifPresent(System.out::println);
		//anyMatch() - returns boolean
		//Check whether any employee belongs to the Finance department.
		boolean hasFinanceEmployee = employees.stream()
				.anyMatch(emp -> emp.getDepartment().equals("Finance"));
	
		System.out.println(hasFinanceEmployee);
		
		//allMatch() - checks every element satisfies a condition
		boolean allEmployeeAbove40K = employees.stream().allMatch(emp -> emp.getSalary() > 40000);
		System.out.println(allEmployeeAbove40K);
		
		boolean allEmployeeAbove50K = employees.stream().allMatch(emp -> emp.getSalary() > 50000);
		System.out.println(allEmployeeAbove50K);
	
		//noneMatch()
		boolean noEmployeeAbove150K = employees.stream()
			    .noneMatch(emp -> emp.getSalary() > 150000);

		System.out.println(noEmployeeAbove150K); //true
		//Check whether no employee belongs to the Marketing department.
		boolean noEmployeeInMarketing = employees.stream()
				.noneMatch(emp -> emp.getDepartment().equals("Marketing"));
		System.out.println(noEmployeeInMarketing);
	
		//parallelStream
		employees.parallelStream()
	    .forEach(emp ->
	        System.out.println(
	            Thread.currentThread().getName() + " : " + emp.getName()
	        )
	    );
		
		employees.parallelStream()
	    .forEach(System.out::println);
		
		//preserved encounter order
		employees.parallelStream()
	    .forEachOrdered(System.out::println);
		
		//Find the highest-paid employee.
		employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).limit(1).forEach(System.out::println);
		
		//improved way
		Optional<Employee> highestPaidEmployee = employees.stream()
			    .max(Comparator.comparing(Employee::getSalary));

			highestPaidEmployee.ifPresent(System.out::println);
		
		//Find the second-highest distinct salary.
		employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).distinct().limit(2).skip(1).forEach(System.out::println);
		
		//improved way
		Optional<Double> secondHighestSalary = employees.stream()
			    .map(Employee::getSalary)
			    .distinct()
			    .sorted(Comparator.reverseOrder())
			    .skip(1)
			    .findFirst();

			secondHighestSalary.ifPresent(System.out::println);
		//Group employees by department and average salary for each department.
		Map<String, Double> averageSalaryByDepartment  = employees.stream()
				.collect(Collectors.groupingBy(
						Employee::getDepartment,
						Collectors.averagingDouble(Employee::getSalary)));
		averageSalaryByDepartment .forEach((dept, avgSalary) -> 
				{
					System.out.println("Department : " + dept);
					System.out.println("Average Salary: " + avgSalary);
				});
		
		//you can combine groupingBy() with several downstream Collectors like
			//averageingDouble(), summingDouble(), counting(), maxBy()
		
		//Find duplicate employee names
		List<String> empNames = List.of("John", "David", "John", "Mary", "Peter", "David");
		//Group names and count occurances
		Map<String, Long> nameCount = empNames.stream().collect(Collectors.groupingBy(name -> name, Collectors.counting()));
		//filter only duplicate names
		nameCount.entrySet().stream()
			.filter(entry -> entry.getValue() > 1)
			.forEach(entry -> System.out.println(entry.getKey()));
		
		//Modify the above code to print the duplicate name and its count.
		
		nameCount.entrySet().stream().filter(entry -> entry.getValue() > 1)
		.forEach(entry-> System.out.println(entry.getKey() + " -> " + entry.getValue()));
		
		//Return the top three highest-paid employees.
		List<Employee> empList = employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).limit(3).toList();
		
		empList.forEach(System.out::println);
	}

}
