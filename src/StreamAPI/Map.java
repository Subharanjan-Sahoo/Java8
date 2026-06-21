package StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

//map() is used to tramsform/convert each element of the stream into another from.
//stream.map(element -> transfromation)
class MapExample {

	// Q1. Convert Names to Uppercase and Print
	public void uppercase() {
		List<String> list = Arrays.asList("Subha", "Satya", "Soumya", "Trilochan", "Babita");
		System.out.println("-- Convert Names to Uppercase -- ");
		list.stream().map(l -> l.toUpperCase()).forEach(System.out::println);
	}

	// Q2 Square Each Number
	public void square() {
		List<Integer> list = Arrays.asList(1, 2, 4, 3, 4, 55, 33, 5, 0, 100);
		System.out.println("-- Square Each Number -- ");

		String result = list.stream().map(l -> l * l).map(String::valueOf).collect(Collectors.joining(","));
		System.out.println(result);

		System.out.println("-- OR --");

		list.stream().map(l -> l * l).forEach(i -> System.out.print(i + ","));
		System.out.println();

	}

	// Q3 Length Of Each String
	public void lengthOfEachString() {
		List<String> list = Arrays.asList("Subha", "Satya", "Soumya", "Trilochan", "Babita");
		System.out.println("-- Length Of Each String --");
		list.stream().map(l -> l + " -> Length " + l.length()).forEach(System.out::println);
	}

//	Q4 Employee details for EmployeeDTO
	public void EmployeeName() {
		List<EmployeeDTO> emp = Arrays.asList(new EmployeeDTO("Ravi", 50), new EmployeeDTO("Saurabh", 50));
		System.out.println("-- Employee details for EmployeeDTO --");
		emp.stream().map(EmployeeDTO::getName).forEach(System.out::println);

	}

//	Q5 Convert Integer to String

	public void IntToString() {
		List<Integer> list = Arrays.asList(10, 50, 60);
		System.out.println("--Convert Integer to String --");

		list.stream().map(String::valueOf).forEach(m -> System.out.print(m + ","));

	}
	
	

}

class Map {
	public static void main(String args[]) {
		MapExample m = new MapExample();

		m.uppercase();
		m.square();
		m.lengthOfEachString();
		m.EmployeeName();
		m.IntToString();
	}
}

class EmployeeDTO {

	String name;
	int age;

	public EmployeeDTO(String name, int age) {
		this.name = name;
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

}