package section3;

public class Employee {

	int eID;
	String empName;
	String email;

	public Employee(int eID, String empName, String email) {
		this.eID = eID;
		this.empName = empName;
		this.email = email;

	}

	@Override
	public String toString() {
		return "ID is : " + eID + "\nEmployee Name is : " + empName + "\nemail is : " + email + "";
	}

	@Override
	public boolean equals(Object o) {
		// DownCasting
		Employee e = (Employee) o;
		return this.eID == e.eID && this.email == e.email;
	}

	public static void main(String[] args) {
		Employee e1 = new Employee(1, "Aparna", "appu@gmail.com");
		System.out.println(e1);
		Employee e2 = new Employee(2, "Anu", "anu@gmail.com");
		System.out.println(e2);
		Employee e3 = new Employee(1, "Anju", "appu@gmail.com");
		System.out.println(e3);
		System.out.println(e1.equals(e2));
		System.out.println(e1.equals(e3));
	}
}