/*
Traffic Light

Write a Java program that takes a character representing a traffic light color ( R, Y,
G for Red, Yellow, Green respectively) as input and prints the corresponding action
using a switch statement. Assume the following mapping:

. R -> Stop
. Y -> Wait
· G -> Go
 */
package programmingEssentials._01_ControlConstructs;
import java.util.Scanner;

public class _13_Switch_Statement_Example {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" Enter color");
		char color = sc.next().charAt(0);
		sc.close();
		performAction(color);
	}
	static void performAction(char color)
	{
		switch(color) {
		case 'R':
			System.out.println("STOP");
			break;
		case 'G':
			System.out.println("GO");
			break;
		case 'Y':
			System.out.println("WAIT");
			break;
			
		default:
			System.out.println("Invalid Output");
		}
	}
}
