package programmingEssentials._04_PatternPrograms;
public class _11_PrintPattern2 {
	public static void main(String[] args) {
		for(int i=1; i<=5; i++) {
			for(int j=4; j>=i; j--) {
				System.out.print("-");
			}
			for (int k=1; k<=i; k++) {
				System.out.print(" *");
			}
			System.out.println();
		}
	}
}
