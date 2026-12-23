package basics._03_TakingUserInput;

import java.util.Scanner;

public class _01_User_Input_In_java_Example1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter byte Value : ");
		byte b = sc.nextByte();
		System.out.println(b);
		sc.close();
	}
}
