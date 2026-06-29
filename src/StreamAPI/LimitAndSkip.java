package StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class LimitAndSkipExample {

	// Question 1: Print First 5 Numbers
	public static void first5No() {

		System.out.println("-- Print First 5 Numbers --");
		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12);
		list.stream().limit(5).forEach(System.out::print);
	}

	// Question 2: Skip First 3 Numbers

	public static void skipFirst3No() {
		System.out.println();
		System.out.println("-- Skip First 3 Numbers --");
		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12);
		list.stream().skip(3).forEach(System.out::print);
	}

	// Question 3: Find Second Highest Number ⭐
	public static void secondHighestNumber() {
		System.out.println();
		System.out.println("-- Find Second Highest Number ⭐ --");
		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12);

		int result = list.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();

		System.out.println(result);

		System.out.println("-- Find Third Highest Number --");

		int result1 = list.stream().sorted(Comparator.reverseOrder()).skip(2).findFirst().get();

		System.out.println(result1);
	}

	// Question 5:3 Highest Salaries
	public static void thirdHighestSalaries() {

		System.out.println("-- 3 Highest Salaries --");
		List<Employee4> employees = Arrays.asList(new Employee4(1, "Subha", "IT", 2000L),
				new Employee4(2, "Rahul", "HR", 10000L), new Employee4(3, "Amit", "IT", 50000L),
				new Employee4(2, "Satya", "HR", 60000L));

		String name = employees.stream().sorted(Comparator.comparing(Employee4::getSalary).reversed()).skip(2)
				.findFirst().get().getName();

		System.out.println(name);

		System.out.println("-- First 2 Employee Names --");

		employees.stream().map(Employee4::getName).limit(2).forEach(System.out::print);
	}
}

public class LimitAndSkip {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LimitAndSkipExample.first5No();
		LimitAndSkipExample.skipFirst3No();
		LimitAndSkipExample.secondHighestNumber();
		LimitAndSkipExample.thirdHighestSalaries();
	}

}

class Employee4 {
	private int id;
	private String name;
	private String department;
	private Long salary;

	public Employee4(int id, String name, String department, Long salary) {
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
		return "Employee4 [id=" + id + ", name=" + name + ", department=" + department + ", salary=" + salary + "]";
	}

}
