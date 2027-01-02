/*

A
BB
CCC
DDDD
CCC
BB
A

 */



package programmingEssentials._04_PatternPrograms;
public class _16_PrintPattern {
	public static void main(String[] args) {
		String a = "ABCD";
		int n = a.length();
		
		for(int i=0; i<4; i++) {
			for (int j=i; j>=0; j--) {
				System.out.print(a.charAt(i));
			}
			System.out.println();
		}
		for(int i=2; i>=0; i--) {
			for(int j=i; j>=0; j--) {
				System.out.print(a.charAt(i));
			}
			System.out.println();
		}
	}
}
