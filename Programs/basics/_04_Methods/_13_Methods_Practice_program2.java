/*
Seamlessly Combining Strings: Creating a Method to Concatenate Two Strings in Java

In this exercise, you will write a static method in Java that returns the
concatenation of two strings. Your task is to implement the static method
concatenate that takes two String parameters and returns their
concatenation.
 */

package basics._04_Methods;

public class _13_Methods_Practice_program2 {

	public static void main(String[] args) {
		String res = concatinate("Hello ", "World!");
		System.out.println(res);

	}
	
	static String concatinate(String a, String b) {
		return a + b;
	}

}
