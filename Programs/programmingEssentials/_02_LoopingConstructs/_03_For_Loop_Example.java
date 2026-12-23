/*
Counting Down with a For Loop

Write a Java program that reads an integer N from the user and prints the numbers from N down to 1,
each on a new line. Use a for loop to achieve this.
 */

package programmingEssentials._02_LoopingConstructs;
import java.util.Scanner;

public class _03_For_Loop_Example {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the time From where it should starts");
		int timerStarts = sc.nextInt();
		
		for(int i = timerStarts; i >= 0; i--) {
			System.out.println(i);
		}
		sc.close();
	}
}
