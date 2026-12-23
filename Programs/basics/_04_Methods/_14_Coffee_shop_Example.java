package basics._04_Methods;

public class _14_Coffee_shop_Example {

	static void orderCoffee() {
		System.out.println("Ordered a default coffee");
	}
	
	static void orderCoffee(String type) {
		System.out.println("Ordered a " + type + " coffee");
	}
	
	static String orderCookie() {
		return "Ordered a default Cookie!";
	}
	
	static String orderCookie(String type) {
		return "Ordered a " + type + " Cookie";
	}
	
	
	public static void main(String[] args) {
		orderCoffee();
		orderCoffee("Espresso");
		String orderCookie1 = orderCookie();
		System.out.println(orderCookie1);
		
		String orderCookie2 = orderCookie("Chaco Chip");
		System.out.println(orderCookie2);
	}
}
