package StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

class GrouppingByExample {

//	Q1. Group Employees by Department
	public void EmpDepartment() {

		List<Employee1> employees = Arrays.asList(new Employee1(1, "Subha", "IT", 2000L),
				new Employee1(2, "Rahul", "HR", 10000L), new Employee1(3, "Amit", "IT", 50000L),
				new Employee1(2, "Satya", "HR", 60000L));

		System.out.println("-- Group Employees by Department --");

		Map<String, List<Employee1>> result = employees.stream()
				.collect(Collectors.groupingBy(Employee1::getDepartment));

		System.out.println(result);

		System.out.println("-- Group Employees by Department only Name --");
		Map<String, List<String>> result1 = employees.stream().collect(Collectors.groupingBy(Employee1::getDepartment,
				Collectors.mapping(Employee1::getName, Collectors.toList())));

		System.out.println(result1);
		System.out.println("-- Employee count by Department --");
		Map<String, Long> result2 = employees.stream()
				.collect(Collectors.groupingBy(Employee1::getDepartment, Collectors.counting()));
		System.out.println(result2);

		// Question 5: Highest Salary Employee by Department

		System.out.println("-- Highest Salary Employee by Department --");
		Map<String, Optional<Employee1>> result5 = employees.stream().collect(Collectors
				.groupingBy(Employee1::getDepartment, Collectors.maxBy(Comparator.comparing(Employee1::getSalary))));
		System.out.println(result5);

	}

//	Question 2: Group Numbers into Even and Odd
	public void EvenOrOdd() {

		System.out.println("-- Group Numbers into Even and Odd --");
		List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6);
		Map<String, List<Integer>> result = nums.stream()
				.collect(Collectors.groupingBy(n -> n % 2 == 0 ? "EVEN" : "ODD"));
		System.out.println(result);
	}

}

public class GroupingBy {

	public static void main(String[] args) {

		GrouppingByExample gb = new GrouppingByExample();

		gb.EmpDepartment();
		gb.EvenOrOdd();
	}

}

class Employee1 {
	private int id;
	private String name;
	private String department;
	private Long salary;

	public Employee1(int id, String name, String department, Long salary) {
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