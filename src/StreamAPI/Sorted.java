package StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

class SortedExample {

	// Q1: Sort Numbers Ascending
	public static void noAscending() {
		System.out.println("-- Sort Numbers Ascending --");

		List<Integer> nums = Arrays.asList(5, 2, 8, 1, 4);
		nums.stream().sorted().collect(Collectors.toList()).forEach(System.out::print);
	}
	// Q2: Sort Numbers descending

	public static void noDescending() {
		System.out.println();
		System.out.println("-- Sort Numbers descending --");
		List<Integer> nums = Arrays.asList(5, 2, 8, 1, 4);
		nums.stream().sorted(Comparator.reverseOrder()).forEach(System.out::print);
	}

	// Q3: Sort Strings Alphabetically
	public static void StringAlphabetically() {
		System.out.println();
		System.out.println("-- Sort Strings Alphabetically --");
		List<String> names = Arrays.asList("Rahul", "Subha", "Amit");
		names.stream().sorted().forEach(name -> System.out.print(name + ","));
	}

//	 Question 7: Sort Employees by Salary Descending
	public static void salaryDescending() {
		System.out.println();
		System.out.println("-- Sort Employees by Salary Descending --");
		List<Employee3> employees = Arrays.asList(new Employee3(1, "Subha", "IT", 2000L),
				new Employee3(2, "Rahul", "HR", 10000L), new Employee3(3, "Amit", "IT", 50000L),
				new Employee3(2, "Satya", "HR", 60000L));
		employees.stream().sorted(Comparator.comparing(Employee3::getSalary).reversed()).collect(Collectors.mapping(Employee3::getSalary,Collectors.toList())).forEach(System.out::println);;

	}

}

public class Sorted {

	public static void main(String[] args) {

		SortedExample.noAscending();
		SortedExample.noDescending();
		SortedExample.StringAlphabetically();
		SortedExample.salaryDescending();

	}

}

class Employee3 {
	private int id;
	private String name;
	private String department;
	private Long salary;

	public Employee3(int id, String name, String department, Long salary) {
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
		return "Employee1 [id=" + id + ", name=" + name + ", department=" + department + ", salary=" + salary + "]";
	}

}
