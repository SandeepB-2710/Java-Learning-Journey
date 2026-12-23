package basics._04_Methods;

//parameter, No Return Value
public class _01_MethodsExample3 {
	public static void main(String[] args) {
		int num1 = 10, num2 = 5;
		add(num1, num2);
	}
	
	static void add(int num1, int num2)
	{
		int res = num1 + num2;
		System.out.println(res);
	}
}
