/*
Number Parity Check: Odd or Even?

You are provided with a Java program that reads an integer from the user and checks
whether the number is odd or even using a method named checkOddEven . Your
task is to complete the code so that if the number is even (i.e., divisible by 2), it prints
"Even". If the number is odd (not divisible by 2), it prints "Odd".
 */


package programmingEssentials.ControlConstructs;
import java.util.Scanner;

public class _02_ControlConstructs_Example2 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Number");
		
		int number = scan.nextInt();
		
		checkOddEven(number);
		scan.close();
	}
	
	static void checkOddEven(int num) 
	{
		if (num %2 == 0) 
		{
			System.out.println("Enterd Number is Even");
		}
		else
		{
			System.out.println("Enterd Number is Odd");
		}
	}
}
