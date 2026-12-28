package com.example.java8.reflection;

public class Employee {
	private int id;
	private String name;
	private String department;
	private double salary;
	public String address;

	public Employee() {}
	public Employee(int id, String name, String department, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.department = department;
		this.salary = salary;
	}

	private Employee(String name) {
		this.name = name;
		System.out.println("Private Constructor executed");
	}
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartmentName(String department) {
		this.department = department;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return id + " | " + name + " | " + department + " | " + salary;
		// return "Employee [id=" + id + ", name=" + name + ", department=" + department
		// + ", salary=" + salary + "]";
	}

	//Added below method for Reflection demo
	public void displayEmployee() {
        System.out.println("Employee details");
    }
	
	public String address() {
		System.out.println("Employee address details");
		return "Address";
	}
	
	private void calculateBonus() {
	    System.out.println("Calculating employee bonus");
	}
	
	private double calculateAnnualBonus(double salary) {
	    return salary * 0.10;
	}
}
