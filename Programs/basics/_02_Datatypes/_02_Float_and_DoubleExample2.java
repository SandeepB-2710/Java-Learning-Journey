package basics._02_Datatypes;

public class _02_Float_and_DoubleExample2 {

	public static void main(String[] args) {
		
		float athlete1Weight = 67.88f;
		float athlete2Weight = 72.12f;
		
		System.out.println("The Weight of Athlete1 is : " + athlete1Weight + " Kg");
		System.out.println("The Weight of Athlete2 is : " + athlete2Weight + " Kg");
		
		double athlete1Time = 9.3456788876533;
		double athlete2Time = 8.4567765434322;
		
		System.out.println("Time taken by Athlete 1 is " + athlete1Time + " Seconds.");
		System.out.println("Time taken by Athlete 2 is " + athlete2Time + " Seconds.");
		
		
		String winner = (athlete1Time > athlete2Time) ? "Athlete 1" : "Athlete 2";
		
		System.out.println("The winner of the Race is " + winner);

	}

}
