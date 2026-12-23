/*
Simple calculator
You are building a simple calculator application. The system should perform different
arithmetic operations based on the operator provided.

Subtask 1

. Declare two double variables num1 and num2 and assign them the values 10.5 and 12.5,
respectively.
. Declare a char variable operator and assign it the value '+'.
. Use a switch-case statement to perform the arithmetic operation based on the operator.
. case '+' Print ("Result: " + (num1 + num2) After that break
. case '-' Print ("Result: " + (num1 - num2)) After that break
. case '*' Print ("Result: "+ (num1 * num2)) After that break
. case '/' Print ("Result: " + (num1 / num2)) After that break
. default Print ("Invalid operator");
· Output format sample:
Result: 23.0
or,
Invalid operator
 */


package programmingEssentials._01_ControlConstructs;

public class _15_Switch_Statement_Example {

	public static void main(String[] args) {
		double num1 = 10.5;
		double num2 = 12.5;
		char operator = '+';
		
		switch (operator) {
		case '+':
			System.out.println("Result: " + (num1 + num2));
			break;
		case '-':
			System.out.println("Result: " + (num1 - num2));
			break;
		case '*':
			System.out.println("Result: " + (num1 * num2));
			break;
		case '/':
			System.out.println("Result: " + (num1 / num2));
			break;
		default:
			System.out.println("Invalid Operator");
			break;
		}
	}
}
