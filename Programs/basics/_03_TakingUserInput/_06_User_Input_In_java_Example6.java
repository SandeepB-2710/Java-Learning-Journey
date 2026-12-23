package basics._03_TakingUserInput;
import java.util.Scanner;

public class _06_User_Input_In_java_Example6 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println(" Enter Double Value : ");
		double input = sc.nextDouble();
		System.out.println(doubleDouble(input));
		
		sc.close();
	}
	
	static double doubleDouble(double input) {
		double res = 2 * input;
		return res;
	}
}
