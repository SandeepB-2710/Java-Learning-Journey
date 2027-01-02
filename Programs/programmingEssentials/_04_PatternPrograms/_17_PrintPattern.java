/*
      *
     * *
    *   *
   *     *
  * * * * *

 */

package programmingEssentials._04_PatternPrograms;
public class _17_PrintPattern {
	public static void main(String[] args) {
		int i,j = 0;
		
		for (i=1; i<=5; i++) {
			for(j=5; j>=i; j--) {
				System.out.print(" ");
			}
			for (int k=1; k<=i; k++) {
				if (k==1 || k==i || i==5) {
					System.out.print(" *");					
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
}
