package programmingEssentials._02_LoopingConstructs;

public class _16_Nested_and_Labeled_Loops {

	public static void main(String[] args) {
		outerLoop:
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				
				if (i*j > 10) {
				System.out.println("Breaking out of both Loops.");
				break outerLoop;
				}
			System.out.println("i = " + i + " j = " + j);
			}
		}
	}
}
