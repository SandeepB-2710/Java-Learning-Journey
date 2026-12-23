package basics._02_Datatypes;

public class _05_BooleanDataTypeExample2 {
	public static void main (String[] args) {
		int a = 5;
		int b = 33;
		
		boolean isGreater = (a>b);
		boolean isLesser = (a<b);
		boolean isEqual = (a==b);
		boolean notequal = (a!=b);
		
		System.out.println( a + " > " + b + " = " + isGreater);
		System.out.println( a + " < " + b + " = " + isLesser);
		System.out.println( a + " == " + b + " = " + isEqual);
		System.out.println( a + " != " + b + " = " + notequal);
	}

}
