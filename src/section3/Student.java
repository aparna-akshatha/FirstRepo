package section3;

public class Student {
	int sId;
	String sName;
	String email;
	int age;

	public Student(int sid, String sName, String email, int age) {
		super();
		this.sId = sid;
		this.sName = sName;
		this.email = email;
		this.age = age;
	}

	@Override
	public String toString() {
		return "Student sid=" + sId + ", sName=" + sName + ", email=" + email + ", age=" + age + "";
	}

	@Override
	public boolean equals(Object o) {
		Student s = (Student) o;       //Downcasting
		return this.sId == s.sId;
	}
	
	@Override
	public int hashCode() {
		 return sId;
	}
	public static void main(String[] args) {
		Student s1 = new Student(1, "Aparna", "appu@gmail.com", 30);
		System.out.println(s1);
		Student s2 = new Student(2, "Anu", "anu@gmail.com", 31);
		System.out.println(s2);
		Student s3 = new Student(1, "Anju", "anj@gmail.com", 30);
		System.out.println(s3);
		System.out.println("============================");
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s3));
		System.out.println("==============================");
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		System.out.println(s3.hashCode());
		
	}
}