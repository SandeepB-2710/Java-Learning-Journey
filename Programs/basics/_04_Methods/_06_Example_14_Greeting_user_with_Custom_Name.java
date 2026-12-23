package basics._04_Methods;

public class _06_Example_14_Greeting_user_with_Custom_Name {
	static String getGreeting(String name) {
		return "Hello " + name + "! Welcome to Java Course.";
	}

	public static void main(String[] args) {
		String greetingMessage = getGreeting("Sandeep");
		System.out.println(greetingMessage);
	}
}
