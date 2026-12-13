/*
Senior Citizen Check Based on Age

You are provided with a Java program that reads an integer representing a person's
age and checks whether the age qualifies them as a senior citizen using a method
named checkSeniorCitizen . Your task is to complete the code so that if the age is 60
or above, it prints "Senior Citizen". Otherwise, if the age is below 60, it prints "Not
Senior Citizen".
*/


package programmingEssentials.ControlConstructs;
import java.util.Scanner;

public class _03_ControlConstructs_Example3 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Your Age : ");
		int age = scan.nextInt();
		
		checkAge(age);
		scan.close();
	}
	
	static void checkAge(int age)
	{
		if(age >= 60) 
		{
			System.err.println("Senior Citizen.");
		}
		else 
		{
			System.err.println("Not a Senior Citizen.");
		}
	}
}
