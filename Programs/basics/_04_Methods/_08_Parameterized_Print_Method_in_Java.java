/*
Implementing a Parameterized Print Method in Java

In this exercise, you will write a static method in Java that prints a given
string to the console. Your task is to implement the static method printString
that takes a String parameter and prints it to the console. For this task, use
the hard-coded value "Hello, World!".
*/

package basics._04_Methods;

public class _08_Parameterized_Print_Method_in_Java {
	public static void main(String[] args) {
		printString("Hello World");
	}
	static void printString(String message) 
	{
		System.out.println(message);
	}
}
