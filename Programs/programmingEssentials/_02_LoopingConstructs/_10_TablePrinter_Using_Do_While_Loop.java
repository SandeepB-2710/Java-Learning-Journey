/*
Table printer
You are building a simple application to print the multiplication table of a given
number. The application should use a do-while loop to perform this task.
 */

package programmingEssentials._02_LoopingConstructs;
import java.util.Scanner;

public class _10_TablePrinter_Using_Do_While_Loop {
	public static void main(String[] args) {
		System.out.println("Which Table you want to Print.");
		Scanner sc = new Scanner(System.in);
		
		int table = sc.nextInt();
		sc.close();
		
		PrintTable(table);
	}
	
	static void PrintTable(int num) {
		int multiplier = 1;
		do {
			System.out.println(num + " * " + multiplier + " = " + num * multiplier );
			multiplier++;
		} while (multiplier <= 10);
	}
}
