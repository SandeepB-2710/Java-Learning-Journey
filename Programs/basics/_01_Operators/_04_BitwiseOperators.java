package basics._01_Operators;

public class _04_BitwiseOperators {
	public static void main (String[] args) {
		 int x = 12; //  1100 in binary.
		 int y = 7;  //  0111 in binary.
		 
		 System.out.println(" Bitwise AND: " + (x & y));  // 0100 (4 in decimal)
		 System.out.println(" Bitwise OR: " + (x | y));   // 1111 (15 in decimal)
		 System.out.println(" Bitwise XOR: " + (x ^ y));  // 1011 (11 in decimal)
		 System.out.println(" Bitwise NOT: " + (~x));     // 0011 (-13 in decimal)
		 System.out.println(" Left Shift: " + (x << 2));  // 110000 (48 in decimal)
		 System.out.println(" Right Shift: " + (x >> 2));  // 0011 (3 in decimal)
		 System.out.println(" Unsigned Right Shift: " + (x >>> 2));  // 0011 (3 in decimal)
		 
	}

}
