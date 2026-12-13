/*
Check if a Number is Multiple of 5 in Java

You are provided with a partial Java program that reads an integer from the user and
checks whether the number is a multiple of 5 using a method named
checkMultipleOfFive . Your task is to complete the code so that if the number is
divisible by 5 (i.e., number % 5 == 0 ), the program should print "Multiple of 5" .
*/

package programmingEssentials.ControlConstructs;
import java.util.Scanner;

public class _01_ControlConstructs_Example01 {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number :");
		int num = sc.nextInt();
		
		checkMultipleOfFive(num);
		sc.close();
	}
	
	static void checkMultipleOfFive(int number) 
	{
		 if(number %5 == 0) 
		 {
			 System.out.println("Entered Number is Multiple of Five");
		 }
		 System.out.println("Program Ended !");
	}

}
