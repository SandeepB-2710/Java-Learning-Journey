/*
Calculating and Displaying the Square of an Integer in Java

In this exercise, you will write a static method in Java that prints the square of
an integer to the console. Your task is to implement the static method
printSquare that takes an integer parameter and prints its square. For this
task, use the hard-coded value 5.
 */

package basics._04_Methods;

public class _10_Display_the_Square_of_an_Integer {

	public static void main(String[] args) {
		square(5);
	}
	
	static void square(int a) {
		System.out.println(a * a);
	}
}
