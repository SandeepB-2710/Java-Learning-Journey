package programmingEssentials._03_JumpStatements;

public class _05_Continue_JumpStatement {

	public static void main(String[] args) {
		int sum = 0;
		for (int i = 1; i<=10; i++) {
			if(i%3==0) {
				System.out.println("Number " + i + " Skipped");
				continue;
			}
			sum += i;
			System.out.println("Number " + i + " is added. Current Sum: " + sum);
		}
	}
}
