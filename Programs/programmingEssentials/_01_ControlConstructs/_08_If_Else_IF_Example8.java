/*
Check if a Number is Positive, Negative, or Zero

Write a Java program that reads an integer from the user and determines whether it is
positive, negative, or zero using an if-else ladder. Complete the given boilerplate code
to achieve this.
 */


package programmingEssentials._01_ControlConstructs;
import java.util.Scanner;

public class _08_If_Else_IF_Example8 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	
		System.out.println("Enter Number : ");
		
		int num = sc.nextInt();
		sc.close();
		
		checkNumber(num);
	}
	static void checkNumber(int number)
	{
		if (number > 0) {
			System.out.println("The number is Positive.");
		}
		else if (number < 0){
			System.out.println("The number is Negative.");
		}
		else if (number == 0){
			System.out.println("The number is 0.");
		}
	}
}
