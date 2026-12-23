package basics._01_Operators;

public class _06_TernaryOperatorExample4 {

	public static void main(String[] args) {
		 var  num = -25;
		 
		 var result = (num %2==0) ? ((num>0) ? "Even-Positive" : "Even-Negative") : ((num>0) ? "Odd-Postitve" : "Odd-Negative");
		 
		 
		 System.out.println(result);

	}

}
