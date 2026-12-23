/*
Calculating and Returning the Square of a Double in Java

In this exercise, you will write a static method in Java that returns the square
of a double value. Your task is to implement the static method square that
takes a double parameter and returns its square.
 */

package basics._04_Methods;

public class _13_Methods_Practice_program3 {

	public static void main(String[] args) {
		double s = getSquare(12345678);
		System.out.println(s);

	}
	
	static double getSquare(double num1) {
		return num1 * num1;
	}

}
