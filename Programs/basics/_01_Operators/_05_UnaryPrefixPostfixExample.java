package basics._01_Operators;

public class _05_UnaryPrefixPostfixExample {

	public static void main(String[] args) {
		int a = 5;
		int b ;
		
		 b= ++a;
		 
		 System.out.println(" a:" + a + ", b:" + b);
		 
		 a=5;
		 b = a++;
		 System.out.println(" a:" + a + ", b:" + b);
		 
		 
		 a=5;
		 b= --a;
		 System.out.println(" a:" + a + ", b:" + b);
		 
		 a=5;
		 b = a--;
		 System.out.println(" a:" + a + ", b:" + b);

	}

}
