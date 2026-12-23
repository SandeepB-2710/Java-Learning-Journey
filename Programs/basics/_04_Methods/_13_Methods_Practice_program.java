/*
Efficient Division: Calculating and Returning the Quotient of Two Floats in Java

In this exercise, you will write a static method in Java that returns the
quotient of two float values. Your task is to implement the static method
quotient that takes two float parameters and returns their quotient.
 */

package basics._04_Methods;

public class _13_Methods_Practice_program {

	public static void main(String[] args) {
		float res = getQuotient(99.99f, 3.3f);
		System.out.println(res);

	}
	
	static float getQuotient(float a, float b) {
		return a/b;
	}

}
