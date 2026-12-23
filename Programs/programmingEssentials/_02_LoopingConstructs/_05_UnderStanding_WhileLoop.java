/*
Factorial calculator

You are building a simple application to calculate the factorial of a given number. The application should
use a while loop to calculate the factorial.

Subtask 1

Calculate the Factorial of a Number
. Declare an integer variable number and assign it the value 5.
. Declare another integer variable factorial and initialize it to 1.
. Use a while loop
. With condition number > 0
. Inside that put factorial *= number
. After that decrement the value of number by 1 using -- operator
. After while loop print ("Factorial: " + factorial)
 */


package programmingEssentials._02_LoopingConstructs;

public class _05_UnderStanding_WhileLoop {
	public static void main(String[] args) {
		
		int number = 5;
		int factorial = 1;
		
		while (number > 0) {
			factorial *=number;
			number--;
		}
		System.out.println("Factorial " + factorial);
	}
}
