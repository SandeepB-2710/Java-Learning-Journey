package basics._01_Operators;

public class _04_BitwiseOperatorsANDexample {

	public static void main(String[] args) {
		int a = 4; // 0100 in binary
		int b = 5; // 0101 in binary
		
		int result1 = (a & b);
		int result2 = (a | b);
		
		System.out.println( " a & b : " + result1 );
		System.out.println( " a | b : " + result2 );

	}

}
