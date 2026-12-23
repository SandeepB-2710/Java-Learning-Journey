package programmingEssentials._03_JumpStatements;

public class _04_Break_JumpStatement {

	public static void main(String[] args) {
		
		int num = 10;
		
		do {
			System.out.println("Java is cool.");
			num--;
			if (num == 5) {
				break;
			}
		} while (num>0);
	}
}
