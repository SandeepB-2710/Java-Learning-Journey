/*
Season Identifier

Write a Java program that takes an integer representing a month number (1-12) as
input and prints the corresponding season using a switch statement. Assume the
following mapping:

· 1, 2, 12 -> Winter
· 3, 4, 5 -> Spring
· 6, 7, 8 -> Summer
. 9, 10, 11 -> Autumn
 */

package programmingEssentials._01_ControlConstructs;
import java.util.Scanner;

public class _12_Switch_Statement_Example {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Month Number : ");
		int month = sc.nextInt();
		sc.close();
		whichSeason(month);
	}
	
	static void whichSeason(int month) {
		switch(month) {
		case 1:
			System.out.println("Winter");
			break;
		case 2:
			System.out.println("Winter");
			break;
		case 3:
			System.out.println("Spring");
			break;
		case 4:
			System.out.println("Spring");
			break;
		case 5:
			System.out.println("Spring");
			break;
		case 6:
			System.out.println("Summer");
			break;
		case 7:
			System.out.println("Summer");
			break;
		case 8:
			System.out.println("Summer");
			break;
		case 9:
			System.out.println("Autumn");
			break;
		case 10:
			System.out.println("Autumn");
			break;
		case 11:
			System.out.println("Autumn");
			break;
		case 12:
			System.out.println("Winter");
			break;
		default:
			System.out.println("There are only 12 months not more than that.");
		}
	}
}
