/*
Interactive Coding Fun: Print 'Coding is Fun' N Times with User Input
Write a Java program that takes an integer n as input from the user and prints the
message "Coding is Fun" n times using a while loop.
 */


package programmingEssentials._02_LoopingConstructs;
import java.util.Scanner;

public class _09_UnderStanding_WhileLoop {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter an Integer: ");
		
		int n = sc.nextInt();
		sc.close();
		
		while (n >= 1) {
			System.out.println("Coding is Fun");
			n--;
		}
	}
}
