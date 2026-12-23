package basics._04_Methods;

public class _03_Cafeteria_Example {
	
	static void prepareChai(String sugarPreference, int numOfCups) 
	{
		System.out.println(" Preparing " + numOfCups + " cups of Chai with " + sugarPreference + " Sugar.");
	}

	
	public static void main (String[] args) 
	{
		prepareChai("Medium", 3);
		prepareChai("less", 1);
		prepareChai("Extra", 1);
	}
}
