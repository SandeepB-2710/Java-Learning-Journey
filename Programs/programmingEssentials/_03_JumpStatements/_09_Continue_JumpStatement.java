/*
Write a Java program to calculate and print the sum of squares of numbers from 1 to N, skipping
numbers that are multiples of 4, using a continue statement inside a loop.
 */

package programmingEssentials._03_JumpStatements;
import java.util.Scanner;

public class _09_Continue_JumpStatement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Number :");
		
		int N = sc.nextInt();
		sc.close();
		
		int sum = 0;
		
		System.out.println("Sum of Squares : ");
		for (int i = 1; i <= N ; i++) {
			if (i%4 == 0) {
				continue;
			}
			sum += i*i;
		}
		System.out.println(sum);
	}
}
