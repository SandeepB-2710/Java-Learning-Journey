/*
   * * * * *
     * * * * *
       * * * * *
         * * * * *
           * * * * *
 */

package programmingEssentials._04_PatternPrograms;
public class _15_PrintPattern {
	public static void main(String[] args) {
		for(int i=1; i<=5; i++) {
			for(int j=1; j<=i; j++) {
				System.out.print("  ");
			}
			for (int k=1; k<=5; k++) {
				System.out.print(" *");
			}
			System.out.println();
		}
	}
}
