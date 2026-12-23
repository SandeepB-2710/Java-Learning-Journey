package basics._03_TakingUserInput;
import java.util.Scanner;

public class _04_User_Input_In_java_Example4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println(" Enter the Long Value : ");
		Long num = sc.nextLong();
		
		System.out.println(num);
		sc.close();
	}
}
