/*
Efficiently Computing and Returning a Sum in Java

In this exercise, you will write a static method in Java that returns the sum of
two predefined integers. Your task is to implement the static method getSum
that returns the sum of 5 and 3.
 */

package basics._04_Methods;

public class _11_Computing_and_Returning {
	public static void main(String[] args) {
		int res = getSum(5, 3);
		System.out.println(res);
	}
	
	static int getSum(int a, int b) {
		return a+b;
	}
}
