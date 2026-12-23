package basics._03_TakingUserInput;

import java.util.Scanner;

public class _03_User_Input_In_java_Example3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println( " Enter int Value : ");
		int number = sc.nextShort();
		System.out.println(number);
		sc.close();
	}
}
