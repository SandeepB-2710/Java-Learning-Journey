/*
Coding Enthusiasm Countdown
Display a message to user using do while loop
 */

package programmingEssentials._02_LoopingConstructs;
import java.util.Scanner;

public class _12_Usage_of_Do_While_Loop {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Start number :");
		
		int num = sc.nextInt();
		sc.close();
		
		do {
			System.out.println(num);
			num--;
		} while (num > 0);
	}
}
