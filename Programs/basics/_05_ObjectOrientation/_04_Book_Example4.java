package basics._05_ObjectOrientation;

class Book {
	String name;
	void read() {
		System.out.println("Th book is being Read..");
	}
}

public class _04_Book_Example4 {

	public static void main(String[] args) {
		Book b1 = new Book();
		b1.name = "Java Book.";
		System.out.println(b1.name);
		b1.read();
	}
}
