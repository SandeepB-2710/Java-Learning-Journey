/*
Question Description:
Write a Java program that reads an integer N and prints all numbers from 1 to N. However, if any
number in this range is divisible by 5, stop printing further numbers.
 */

package programmingEssentials._03_JumpStatements;
import java.util.Scanner;

public class _02_Break_JumpStatement {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number : ");
		
		int num = sc.nextInt();
		sc.close();
		
		for(int i = 1; i <= num; i++) {
			if (i %5 == 0) {
				System.out.println();
				System.out.println(i + " Is divisible by 5");
				break;
			}
			System.out.print(i + " ");
		}
	}
}
