package programmingEssentials._03_JumpStatements;

class _06_Continue_JumpStatement {

	public static void main(String[] args) {
		
		for (int i=1; i<=20; i++) {
			if (i%3==0 && i%5 == 0) {
				continue;
			}
			System.out.print(" " + i);
		}
	}
}
