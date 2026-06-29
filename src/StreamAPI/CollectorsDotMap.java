package StreamAPI;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

class CollectorsDotMapExample {

	// Question 1: Convert Employee List to Map<Id, Name>
	public static void converListToMap(List<Employee6> employee) {
		System.out.println("-- Convert Employee List to Map<Id, Name> --");
		Map<Integer, String> map = employee.stream().collect(Collectors.toMap(Employee6::getId, Employee6::getName));

		System.out.println(map);
		System.out.println("-- Convert Employee List to Map<Id, Employee> --");
		Map<Integer, Employee6> map1 = employee.stream()
				.collect(Collectors.toMap(Employee6::getId, Function.identity()));
		System.out.println(map1);

		System.out.println("-- Convert Name → Salary --");
		Map<String, Double> map3 = employee.stream()
				.collect(Collectors.toMap(Employee6::getName, Employee6::getSalary));
		System.out.println(map3);
		System.out.println("--**** Convert Department → Name ****--");
		Map<String, String> map4 = employee.stream().collect(
				Collectors.toMap(Employee6::getDepartment, Employee6::getName, (oldValue, newValue) -> oldValue));
		System.out.println(map4);

		System.out.println("-- Name → Name Length --");
		Map<String, Integer> map5 = employee.stream()
				.collect(Collectors.toMap(Employee6::getName, e -> e.getName().length()));
		System.out.println(map5);

		System.out.println("-- Convert Employee List to LinkedHashMap  (This preserves insertion order)--");

		Map<Integer, String> map6 = employee.stream()
				.collect(Collectors.toMap(Employee6::getId, Employee6::getName, (a, b) -> a, LinkedHashMap::new));

		System.out.println(map6);
	}

}

public class CollectorsDotMap {

	public static void main(String[] args) {
		List<Employee6> employees = Arrays.asList(new Employee6(101, "Subha", "IT", 70000, 25, true),
				new Employee6(102, "Rahul", "HR", 50000, 30, true), new Employee6(103, "Amit", "IT", 80000, 28, false),
				new Employee6(104, "John", "Finance", 60000, 35, true),
				new Employee6(105, "Priya", "HR", 55000, 27, false), new Employee6(106, "Ankit", "IT", 75000, 29, true),
				new Employee6(107, "Sneha", "Finance", 65000, 31, true),
				new Employee6(108, "Riya", "Sales", 45000, 24, true),
				new Employee6(109, "Karan", "Sales", 48000, 26, false),
				new Employee6(110, "Neha", "IT", 90000, 32, true));

		CollectorsDotMapExample.converListToMap(employees);

	}

}

class Employee6 {

	private int id;
	private String name;
	private String department;
	private double salary;
	private int age;
	private boolean active;

	public Employee6(int id, String name, String department, double salary, int age, boolean active) {
		this.id = id;
		this.name = name;
		this.department = department;
		this.salary = salary;
		this.age = age;
		this.active = active;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getDepartment() {
		return department;
	}

	public double getSalary() {
		return salary;
	}

	public int getAge() {
		return age;
	}

	public boolean isActive() {
		return active;
	}

	@Override
	public String toString() {
		return "Employee6 [id=" + id + ", name=" + name + ", department=" + department + ", salary=" + salary + ", age="
				+ age + ", active=" + active + "]";
	}
}