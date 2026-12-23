/*
Sum of Natural Numbers

You are building a simple application to calculate and display the sum of the first ten natural
numbers. The application should use a for loop to calculate the sum of numbers from 1 to
10 and then print the result.

Calculate and Print the Sum of the First Ten Natural Numbers
. Declare an integer variable sum and initialize it to 0.
. Use a for loop with an integer variable i initialized to 1.
. Set the condition to continue the loop as long as i is less than or equal to 10.
. Increment i by 1 in each iteration.
. Inside the loop, add the value of i to sum using += operator .
. After the loop ends, print - ("Sum of the first ten natural numbers: "+ sum)
 */

package programmingEssentials._02_LoopingConstructs;
public class _01_For_Loop_Understanding {
	public static void main(String[] args) {
		int sum = 0;
		
		for(int i=0; i <= 10; i++) {
			sum += i;
		}
		System.out.println("Sum of First 10 natural numbers is = " + sum);
	}
}
