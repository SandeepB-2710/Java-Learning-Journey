// Time Table Example.

package programmingEssentials._01_ControlConstructs;
import java.util.Scanner;

public class _11_Switch_Statement_Example {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the day Number : ");
		int day = sc.nextInt();
		sc.close();
		
		whatToDo(day);

	}
	
	static void whatToDo(int day)
	{
		switch(day) {
		case 1:
			System.out.println("Its Monday! Practice Java");
			break;
		case 2:
			System.out.println("Its Tuesday! Lets Learn SQL");
			break;
		case 3:
			System.out.println("Its Wednesday! Work on DSA");
			break;
		case 4:
			System.out.println("Its Thursday! Its Time for coding Challenge");
			break;
		case 5:
			System.out.println("Its Friday! Prep for Mock Interview.");
			break;
		case 6:
			System.out.println("Its Weekend! Relax or Work on whatever you like");
			break;
		case 7:			
			System.out.println("Its Weekend! Relax or Work on whatever you like");
			break;
		default:
			System.out.println("Whattt!!! Which Day you are talking about.");
		}
	}
}
