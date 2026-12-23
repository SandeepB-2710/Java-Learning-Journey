package programmingEssentials._01_ControlConstructs;

public class _14_Switch_Statement_Example {
	public static void main(String[] args) {
		
		int fruitCode = 2;
		
		switch(fruitCode) {
		case 1:
			System.out.println("Apple");
			break;
		case 2:
			System.out.println("Banana");
			break;
		case 3:
			System.out.println("Grapes");
			break;
		case 4:
			System.out.println("Pineapple");
			break;
		case 5:
			System.out.println("Mango");
			break;
		default:
			System.out.println("Unknown Fruit");
			break;
		}
	}

}
