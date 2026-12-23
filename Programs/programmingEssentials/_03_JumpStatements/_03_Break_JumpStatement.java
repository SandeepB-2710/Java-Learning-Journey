package programmingEssentials._03_JumpStatements;

public class _03_Break_JumpStatement {

	public static void main(String[] args) {
		
		for (int i=1; i<=10; i++) {
			if (i == 5) {
				break;
			}
			System.out.println("Java is Fun!");
		}
	}
}
