package basics._04_Methods;

public class _01_MethodsExample6 {
	
	static int addNumbers(int a, int b)
	{
		return a + b;
	}

	public static void main(String[] args) {
		
		int sum = addNumbers(10,5);
		System.out.println("Sum = " + sum);
	}
}
