package programmingEssentials.ControlConstructs;
import java.util.Scanner;

public class _04_ControlConstructs_Example4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Age : ");
		int age = sc.nextInt();
		
		checkEligibility(age);
		sc.close();
	}
	
	static void checkEligibility(int age) 
	{
		if (age >= 18 )
		{
			System.out.println("Eligible to Vote..");
		}
		else
		{			
			System.out.println("Not Eligible to Vote..");
		}
	}
}
