package basics._03_TakingUserInput;
import java.util.Scanner;

public class _05_User_Input_In_java_Example5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a Word : ");
		String line = sc.nextLine();
		System.out.println(line);
		
		sc.close();

	}

}
