package basics._05_ObjectOrientation;

class Dog {
	void bark() {
		System.out.println(" The dog is barking...");
	}
}

public class _06_Dog_Example6 {

	public static void main(String[] args) {
		Dog d = new Dog();
		d.bark();
		
		new Dog().bark();  //Anonymous Object
	}
}
