package liststudy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MyEmployee {

	public static void main(String[] args) {

		Employee e1 = new Employee(102, "raj", 56000);
		Employee e2 = new Employee(104, "neha", 62000);
		Employee e3 = new Employee(101, "tina", 35000);
		Employee e4 = new Employee(103, "jay", 47000);
		Employee e5 = new Employee(105, "sam", 25000);

		// List<Employee> emps = Arrays.asList(e1,e2,e3,e4,e5);

		List<Employee> emps = new ArrayList<>();

		emps.add(e1);
		emps.add(e2);
		emps.add(e3);
		emps.add(e4);
		emps.add(e5);

		System.out.println("***** All Employees *****");
		for (Employee employee : emps) {

			System.out.println(employee);
		}

		System.out.println("\n***** Sorted Employees *****");

		Collections.sort(emps);

		for (Employee employee : emps) {

			System.out.println(employee);
		}

		// comparable is used to add default sorting for our entity

		System.out.println("\n***** Sorted By Name *****");

		// comparator is used to add external sorting logic

      // NameComparator Inc = new NameComparator();
		
		Collections.sort(emps, new NameComparator());
		
		for (Employee employee : emps) {

			System.out.println(employee);
		}
		

	}

}
