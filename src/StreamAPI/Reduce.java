package StreamAPI;

import java.util.Arrays;
import java.util.List;

class ReduceExample {

	// Question 1: Sum of Numbers

	public static void sumOfNumber() {
		System.out.println("-- Sum of Numbers --");
		List<Integer> list = Arrays.asList(1, 2, 3, 4, 3, 5, 6, 6);
		int result = list.stream().reduce(0, (a, b) -> a + b);
		System.out.println(result);
	}

	// Question 2: Product of Numbers

	public static void productOfNumber() {
		System.out.println("-- Product of Numbers --");
		List<Integer> list = Arrays.asList(1, 2, 3, 4, 3, 5, 6, 6);
		int result = list.stream().reduce(1, (a, b) -> a * b);

		System.out.println(result);
	}

	// Question 3: Find Maximum Number

	public static void maxNumber() {
		System.out.println("-- Find Maximum Number --");
		List<Integer> list = Arrays.asList(1, 2, 3, 4, 3, 5, 6, 6);
		int result = list.stream().reduce(0, (a, b) -> a > b ? a : b);
		System.out.println(result);
	}

	// Question 5: Join Strings

	public static void joinString() {

		System.out.println("-- Join String --");
		List<String> list = Arrays.asList("Subha", "Ranjan", "Sahoo");

		String result = list.stream().reduce("", (a, b) -> a + " " + b);
		System.out.println(result);
	}

	// Question 6: Total Salary of Employees

	public static void totalSalary() {
		System.out.println("-- Total Salary of Employees --");
		List<Employee1> employees = Arrays.asList(new Employee1(1, "Subha", "IT", 2000L),
				new Employee1(2, "Rahul", "HR", 10000L), new Employee1(3, "Amit", "IT", 50000L),
				new Employee1(2, "Satya", "HR", 60000L));

		long result = employees.stream().map(Employee1::getSalary).reduce(0L, (a, b) -> a + b);

		System.out.println(result);
	}
}

public class Reduce {

	public static void main(String[] args) {

		ReduceExample.sumOfNumber();
		ReduceExample.productOfNumber();
		ReduceExample.maxNumber();
		ReduceExample.joinString();
		ReduceExample.totalSalary();

	}

}

class Employee2 {
	private int id;
	private String name;
	private String department;
	private Long salary;

	public Employee2(int id, String name, String department, Long salary) {
		this.id = id;
		this.name = name;
		this.department = department;
		this.salary = salary;
	}

	public String getDepartment() {
		return department;
	}

	public String getName() {
		return name;
	}

	public Long getSalary() {
		return salary;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", department=" + department + ", salary=" + salary + "]";
	}

}