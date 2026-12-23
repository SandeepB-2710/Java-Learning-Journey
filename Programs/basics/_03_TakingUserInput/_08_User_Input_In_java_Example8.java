package basics._03_TakingUserInput;
import java.util.Scanner;

public class _08_User_Input_In_java_Example8 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Word : ");
		
		String input = sc.nextLine();
		
		System.out.println(firstValue(input));
		
		sc.close();

	}
	
	static char firstValue(String value) {
		char ch = value.charAt(0);
		return ch;
		
	}

}
