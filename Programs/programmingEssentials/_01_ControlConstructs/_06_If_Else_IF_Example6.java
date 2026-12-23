package programmingEssentials._01_ControlConstructs;

public class _06_If_Else_IF_Example6 {

	public static void main(String[] args) {
		int age = 25;
		if (age < 18) 
		{
			System.out.println("Ticket Price : Child.");
		}
		else if (age >= 18 && age <= 60)
		{
			System.out.println("Ticket Price : Adult.");			
		}
		else
		{
			System.out.println("Ticket Price : Senior.");			
		}
	}
}
