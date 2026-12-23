/*
You are building a simple application to simulate the process of finding a particular
item in a warehouse. The warehouse has items labeled from 1 to 10. You need to
search for the item labeled 6, and once you find it, you stop the search.
 */

package programmingEssentials._03_JumpStatements;

public class _01_Break_JumpStatement {

	public static void main(String[] args) {
		
		for (int item = 1; item <= 10; item ++) {
			if (item == 6) {
				System.out.println(" Item " + item + " Found, Stopping the search.");
				break;
			}
			System.out.println("Checking Item " + item);
		}
	}
}
