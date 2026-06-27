package StreamAPI;

import java.util.Arrays;
import java.util.List;

class FlatMapExample {

	// Q1. Flatten List of Lists
	public void flattenList() {

		List<List<Integer>> list = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 4), Arrays.asList(5, 6));
		System.out.println("-- Flatten List of Lists --");
		list.stream().flatMap(List::stream).forEach(System.out::print);

		System.out.println();
	}

	// Q2. Count Total Elements
	public void countTotalElements() {
		List<List<Integer>> list = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 4), Arrays.asList(5, 6));
		System.out.println("--  Count Total Elements --");

		long count = list.stream().flatMap(List::stream).count();
		System.out.println("Total element -" + count);

	}

	// Q3. Get Unique Values

	public void uniqueValue() {
		List<List<Integer>> list = Arrays.asList(Arrays.asList(1, 2, 5, 2), Arrays.asList(3, 4, 50),
				Arrays.asList(5, 6, 4));

		System.out.println("-- Get Unique Values --");

		list.stream().flatMap(List::stream).distinct().forEach(System.out::print);

	}

	// Q4. Convert Nested Strings to Uppercase
	public void toUpperCase() {
		List<List<String>> names = Arrays.asList(Arrays.asList("java", "spring"), Arrays.asList("angular", "react"));
		System.out.println("-- Convert Nested Strings to Uppercase --");

		names.stream().flatMap(List::stream).map(String::toUpperCase).forEach(m -> System.out.print(m + ","));
		System.out.println();
	}

	// Q5. Employee Skills Example

	public void employeeSkill() {
		List<Employee> employees = Arrays.asList(new Employee("Subha", Arrays.asList("Java", "Spring")),
				new Employee("Rahul", Arrays.asList("Angular", "React")));
		System.out.println("-- Employee Skills Example --");

		employees.stream().map(Employee::getSkills).flatMap(List::stream).forEach(m -> System.out.print(m + ","));
			System.out.println("--   OR -- S");
		employees.stream().map(Employee::getSkills).flatMap(f -> f.stream()).forEach(m -> System.out.print(m + ","));

	}
}

public class FlatMap {

	public static void main(String[] args) {
		FlatMapExample fm = new FlatMapExample();
		fm.flattenList();
		fm.countTotalElements();
		fm.uniqueValue();
		fm.toUpperCase();
		fm.employeeSkill();
	}

}

class Employee {
	private String name;
	private List<String> skills;

	public Employee(String name, List<String> skills) {
		this.name = name;
		this.skills = skills;
	}

	public List<String> getSkills() {
		return skills;
	}
}
