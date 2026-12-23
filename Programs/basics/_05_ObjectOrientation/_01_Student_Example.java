package basics._05_ObjectOrientation;

class Student {
	int rollNo;
	String name;
	int marks;
	
	void Study() {
		System.out.println("Student is studying....");
	}
	
	void Practice() {
		System.out.println("Student is Practicing...");
	}
}

public class _01_Student_Example {

	public static void main(String[] args) {
		Student s1 = new Student();
		
		s1.rollNo = 12;
		s1.name = "Ajay";
		s1.marks = 88;
		
		System.out.println(s1.rollNo);
		System.out.println(s1.name);
		System.out.println(s1.marks);
		
		s1.Study();
		s1.Practice();
		
	}

}
