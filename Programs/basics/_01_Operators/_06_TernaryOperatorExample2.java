package basics._01_Operators;

public class _06_TernaryOperatorExample2 {
	public static void main (String[] args) {
		
		var totalAmount = 1200;
		var discount = (totalAmount>1000) ? "100" : "0";
		System.out.println("Discount : " + discount + " Rupees");
	}

}
