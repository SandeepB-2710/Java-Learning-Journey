// Skipping Odd numbers.

package programmingEssentials._03_JumpStatements;
import java.util.Scanner;

public class _08_Continue_JumpStatement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		

		System.out.println("Enter the end Number:");
		int N = sc.nextInt();
		
		sc.close();
		
		for (int i = 1; i <= N; i++) {
			if (i % 2 != 0) {
				continue;
			}
			System.out.print(i + " ");
		}
	}
}
