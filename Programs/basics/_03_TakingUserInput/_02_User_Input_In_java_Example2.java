package basics._03_TakingUserInput;
import java.util.Scanner;

public class _02_User_Input_In_java_Example2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println( " Enter Short Value : ");
		
		short num = sc.nextShort();
		
		System.out.println(num);
		sc.close();
	}
}
