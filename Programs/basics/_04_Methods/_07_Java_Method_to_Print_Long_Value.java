/*Java Method to Print a Long Value
In this exercise, you will develop a static method in Java that prints a specific
long value to the console. Your task is to implement the static method
printLong that prints the long value 123456789012345L to the console.
 */

package basics._04_Methods;
public class _07_Java_Method_to_Print_Long_Value {
	public static void main(String[] args) 
	{
		long a = 123456789012345l;
		printLong(a);
	}
	
	static void printLong(long a) 
	{
		System.out.println(a);
	}
}
