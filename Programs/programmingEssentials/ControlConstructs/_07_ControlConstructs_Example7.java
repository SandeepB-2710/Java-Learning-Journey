/*
Determine the Day Type

Write a Java program that reads an integer representing a day of the week (1 for
Monday, 2 for Tuesday, ... , 7 for Sunday) and prints whether it is a Weekday or
Weekend using an if-else ladder. Your task is to complete the given boilerplate code to
achieve this.
 */

package programmingEssentials.ControlConstructs;
import java.util.Scanner;

public class _07_ControlConstructs_Example7 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter day number : ");
		
		int day = sc.nextInt();
		sc.close();
		
		if ( day == 1 | day == 2 | day == 3 | day == 4 | day == 5) 
		{
			System.out.println("Weekday");
		}
		else if (day == 6 | day == 7)
		{			
			System.out.println("Weekend");
		}
		else 
		{			
			System.out.println("Invalid");
		}
	}
}
