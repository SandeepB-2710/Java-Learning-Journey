package basics._04_Methods;

// No Parameter, Return Value.
public class _01_MethodsExample2 {
	public static void main(String[] args) {
		int addres = add();
		System.out.println(addres);
	}
	
	static int add()
	{
		int num1 = 10;
		int num2 = 5;
		int res = num1 + num2;
		return res;
	}
}
