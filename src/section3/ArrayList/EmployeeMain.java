package section3.ArrayList;

import java.util.TreeSet;

public class EmployeeMain {

	public static void main(String[] args) {
		TreeSet<Employee> a1 = new TreeSet();
		
		a1.add(new Employee(11, "Aparna", "Sr. Test Engineer", 2000000));
		a1.add(new Employee(2, "Arna", "Test Analyst", 2000000));
		a1.add(new Employee(30, "Ashu", "Tech Engineer", 2000000));
		a1.add(new Employee(4, "Anju", "Business Test Engineer", 2000000));
		
		for (Employee e:a1)
			System.out.println(e.eid+" "+e.name+" "+e.salary+"  "+e.designation);
	}
}
