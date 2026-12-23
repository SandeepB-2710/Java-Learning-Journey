package basics._04_Methods;

public class _04_Example_9_Sending_Invitations {
	
	static void sendInvitation(String studentName, String eventName) 
	{
		System.out.println(" Dear " + studentName + "\nYou are Invited To the " + eventName + "\nSeeyou there!");
	}

	public static void main(String[] args) {
		
		sendInvitation("Sahana", "Java BootCamp");
		sendInvitation("ajay", "AI Master Class");
	}
}
