package programmingEssentials.ControlConstructs;

public class _10_ControlConstructs_Example10 {

	public static void main(String[] args) {
		int time = 10;
		
		if (time >= 0 && time <= 11 ) {
			System.out.println("Good Morning!");
		}
		else if (time >= 12 && time >= 16) {
			System.out.println("Good Afternoon!");
		}
		else if (time >= 17 && time <= 23) {
			System.out.println("Good Evening!");
		}
	}
}
