package programmingEssentials._01_ControlConstructs;
import java.util.Scanner;

public class Pizza_Or_Burger {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("whats on your Mind!");
		System.out.println("Press 1 For Pizza");
		System.out.println("      2 For Burger");
		
		int mainItem = sc.nextInt();
		
		System.out.println("Press 1 For Cake");
		System.out.println("      2 For Pepsi");
		
		int sideItem = sc.nextInt();
		
		sc.close();
		
		yourOrder(mainItem, sideItem);

	}
	
	static void yourOrder(int mainItem, int sideItem)
	{
		if (mainItem == 1) {
			System.out.println("Here is your Pizza.");
		} 
		else if (mainItem == 2)
		{
			System.out.println("Here is your Burger.");			
		}
		else {
			System.out.println("Invalid Item");						
		}
		
		
		if (sideItem == 1) {
			System.out.println("Here is your cake.");
		} 
		else if (sideItem == 2)
		{
			System.out.println("Here is your Pepsi.");			
		}
		else {
			System.out.println("Invalid Item");						
		}
	}

}
