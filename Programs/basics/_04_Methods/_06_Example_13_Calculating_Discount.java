package basics._04_Methods;

public class _06_Example_13_Calculating_Discount {
	
	static double calculateDiscount(double originalPrice, double discountRate) {
		double discountAmount = originalPrice * (discountRate/100);
		double discountedPrice = originalPrice - discountAmount;
		return discountedPrice;
	}

	public static void main(String[] args) {
		
		double originalPrice = 600;
		double discountRate = 11;
		
		double finalPrice = calculateDiscount(originalPrice, discountRate);
		System.out.println("Final Price after Discount is : " + finalPrice);
	}

}
