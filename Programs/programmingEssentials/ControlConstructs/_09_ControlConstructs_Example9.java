/*
Determine the Size Category of a Number

Write a Java program that reads an integer from the user and classifies it as "Small",
"Medium", or "Large" using an if-else ladder. The criteria for classification are as
follows:

. Number < 10: Small
. Number >= 10 and < 100: Medium
. Number >= 100: Large
 */


package programmingEssentials.ControlConstructs;
import java.util.Scanner;

public class _09_ControlConstructs_Example9 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number : ");
		int number = sc.nextInt();
		sc.close();
		determineSize(number);
	}
	
	static void determineSize(int num)
	{
		if (num < 0){
			System.out.println("SMALL");
		}
		else if (num >= 10 && num < 100) {			
			System.out.println("MEDIUM");
		}
		else if (num >= 100){
			System.out.println("LARGE");			
		}
	}
}
