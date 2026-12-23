/*
 Seamlessly Combining Strings: A Java Method for String Concatenation

In this exercise, you will write a static method in Java that prints the
concatenation of two strings to the console. Your task is to implement the
static method printConcatenation that takes two String parameters and
prints their concatenation. For this task, use the hard-coded values "Hello, "
and "World!".
 */
package basics._04_Methods;

public class _09_Java_Method_for_String_Concatination {
	public static void main(String[] args) {
		printString("Hello", "World!");
	}
	
	static void printString(String str1, String str2 ) {
		 System.out.println(str1 + " " + str2);
	}
}
