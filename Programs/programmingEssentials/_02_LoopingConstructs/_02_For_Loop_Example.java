package programmingEssentials._02_LoopingConstructs;
import java.util.Scanner;

public class _02_For_Loop_Example {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number : ");
		int num = sc.nextInt();
		sc.close();
		int sum = 0;
		
		for (int i = 0; i <= num; i++) {
			sum += i;
		}
		System.out.println(sum);
	}
}
