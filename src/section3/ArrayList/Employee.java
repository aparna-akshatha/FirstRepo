package section3.ArrayList;

public class Employee implements Comparable {
	int eid;
	String name;
	String designation;
	double salary;

	public Employee(int eid, String name, String designation, double salary) {
		this.eid = eid;
		this.name = name;
		this.designation = designation;
		this.salary = salary;
	}
	
	@Override 
	public String toString() {
		return "eid ="+eid+",name = "+name+",designation = "+designation+",salary= "+salary+"\n";
	}
	
	@Override
	public int compareTo(Object o) {
		Employee e = (Employee)o;
		if(this.eid>e.eid)
			return 1;
		else if(this.eid<e.eid)
			return -1;
		else return 0;
	}
}
