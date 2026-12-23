package basics._04_Methods;

//Parameter, Return Value.
public class _01_MethodsExample4 {

	public static void main(String[] args) {
		int num1 = 10, num2 = 5;
		int addres = add(num1, num2);
		System.out.println(addres);
	}
	
	static int add(int num1, int num2) 
	{
		int res = num1 + num2;
		return res;
	}
}
