package basics._04_Methods;

/* 
   A method is a block of code in a program that performs a specific task. 
   It is used to organize and reuse code efficiently.
   Methods can take input values (parameters), perform operations, and return results. 
*/


// No Parameter, No Return Value.
public class _01_MethodsExample1 {
	public static void main(String[] args) 
	{
		add();
	}
	
	static void add()
	{
		int num1 = 10;
		int num2 = 5;
		int res = num1 + num2;
		System.out.println(res);
	}
}
