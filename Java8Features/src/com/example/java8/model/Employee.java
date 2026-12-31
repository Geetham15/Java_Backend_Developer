package com.example.java8.model;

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

}
