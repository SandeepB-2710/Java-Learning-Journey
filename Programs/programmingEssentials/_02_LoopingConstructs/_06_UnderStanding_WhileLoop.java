/*
Print Even Numbers from 1 to N Using a While Loop

Write a Java program that reads an integer N from the user and prints all the even
numbers from 1 to N using a while loop. 
 */


package programmingEssentials._02_LoopingConstructs;
import java.util.Scanner;

public class _06_UnderStanding_WhileLoop {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int n = sc.nextInt();
		sc.close();
		
		int i = 2;
		while (i <= n) {
			System.out.println(i);
			i += 2;
		}
	}
}
