package basics._01_Operators;

public class _03_LogicalOperators {

	public static void main(String[] args) {
		boolean a = true;
		boolean b = false; 
		
		System.out.println();
		
		System.out.println(" a && b : " + (a && b));  // AND: true only when both a and b are true
		System.out.println(" a || b : " + (a || b));  // OR: true when at least one of a or b is true
		System.out.println(" !a     : " + (!a));      // NOT: reverses the value of a
		System.out.println(" !b     : " + (!b));      // NOT: reverses the value of b
	}
}
