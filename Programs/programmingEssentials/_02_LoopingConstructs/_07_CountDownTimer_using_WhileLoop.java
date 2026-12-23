/*Countdown Timer Using While Loop

Write a Java program that reads an integer N from the user and prints all the numbers
from N to 1 using a while loop. 
 */

package programmingEssentials._02_LoopingConstructs;
import java.util.Scanner;

public class _07_CountDownTimer_using_WhileLoop {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Start time:");
		
		int t = sc.nextInt();
		sc.close();
		int i = t;
		
		while (i >= 1 ) {
			System.out.println(i);
			i--;
		}
	}
}
