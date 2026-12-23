/* 
A Java Method to Print '#'

In this exercise, you will write a static method in Java that prints a specific
character to the console. Your task is to implement the static method
printCharacter that prints the character 'A' to the console.
*/

package basics._04_Methods;

public class _07_Java_Method_to_Print_Character {
	public static void main(String[] args) {
		char ch = '*';
		printCharacter(ch);
	}
	
	static void printCharacter(char ch) 
	{
		System.out.println(ch);
	}
}
