/*
Factorial Fun with User Input Magic

Write a program that takes two integers, ( N ) and ( M ), as input and calculates their factorials
using a do-while loop. Assume ( N ) and (M ) are non-negative integers.
 */

package programmingEssentials._02_LoopingConstructs;
import java.util.Scanner;

public class _11_Factorial_with_User_Input {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the first number to find factorial");
		int M = sc.nextInt();
		
		System.out.println("Enter the second number to find factorial");
		int N = sc.nextInt();
		
		int a = 1;
		int b = 1;
		
		for(int i = 1; i <= M; i++) {
			a *= i;
		}
		
		for(int j = 1; j <= N; j++) {
			b *= j;
		}

		System.out.println("Factoriual of " + M + " is " + a);
		System.out.println("Factoriual of " + N + " is " + b);
		sc.close();
	}

}
