package basics._05_ObjectOrientation;

class Car{
	void drive() {
		System.out.println(" The Car is being Driven..");
	}
}

public class _05_Car_Example5 {

	public static void main(String[] args) {
		Car c = new Car();
		c.drive();
	}
}
