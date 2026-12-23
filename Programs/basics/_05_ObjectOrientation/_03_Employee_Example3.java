package basics._05_ObjectOrientation;

class Employee {
	void work() {
		System.out.println("Employee is Working..");
	}
}

public class _03_Employee_Example3 {

	public static void main(String[] args) {
		Employee em = new Employee();
		em.work();
	}
}
