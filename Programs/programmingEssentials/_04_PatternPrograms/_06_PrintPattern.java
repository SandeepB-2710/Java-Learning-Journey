/*

 * * * * *
 * * * *
 * * *
 * *
 *

 */

package programmingEssentials._04_PatternPrograms;
public class _06_PrintPattern {
	public static void main(String[] args) {
		for (int i=1; i<=5; i++) {
			for (int j=6; j>i; j--) {
				System.out.print(" *");
			}
			System.out.println();
		}
	}
}
