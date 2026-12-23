package basics._04_Methods;

public class _05_Example_11_Default_Temperature {
	
	static float getDefaultTemperature() 
	{
		return 25.5f;
	}

	public static void main(String[] args) {
		
		float temperature = getDefaultTemperature();
		System.out.println(" Default Room Temperature is " + temperature + " degree C");
	}

}
