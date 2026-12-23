package basics._01_Operators;

public class _03_LogicalOperatorsExample2 {
	public static void main(String[] args) {
		var x = 30;
		var result = (x > 28) && (x < 31);
		System.out.println(result);
		
		var result2 = (x > 200) && (x < 31);
		System.out.println(result2);
		
		var result3 = (x > 28) && (x < 15);
		System.out.println(result3);
		
	}
}
