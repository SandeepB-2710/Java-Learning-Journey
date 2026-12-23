package basics._03_TakingUserInput;
import java.util.Scanner;

public class _07_User_Input_In_java_Example7 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number to find Square : ");
		int num = scan.nextInt();
		System.out.println(Square(num));
		
		scan.close();
		
	}
	
	static int Square(int num) {
		int res = num * num;
		return res;
	}
}
