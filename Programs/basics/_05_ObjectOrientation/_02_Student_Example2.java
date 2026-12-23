package basics._05_ObjectOrientation;

class NewStudent{
	void Study() {
		System.out.println("Student is Studying now...");
	}
}

public class _02_Student_Example2 {

	public static void main(String[] args) {
		NewStudent s1 = new NewStudent();
		s1.Study();
	}
}
