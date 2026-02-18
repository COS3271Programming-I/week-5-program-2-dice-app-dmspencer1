// Dalila Spencer
// 2026-02-16

package dms_week5;

import java.util.Scanner;

public class Program2 {
	static Scanner userinput = new Scanner(System.in);

	public static void main(String[] args) throws InterruptedException {

		int dice1;
		int dice2;
		String repeat = "y";

		while (repeat.equalsIgnoreCase("y")) {
			dice1 = (int) (Math.random() * 6) + 1;
			dice2 = (int) (Math.random() * 6) + 1;

			System.out.println("Dice 1: " + dice1);
			Thread.sleep(400);
			System.out.println("Dice 2: " + dice2);
			Thread.sleep(400);
			System.out.println("Total:  " + (dice1 + dice2));
			Thread.sleep(700);

			System.out.println("\nWould you like to roll again? (y/n): ");
			repeat = userinput.nextLine();
		

		} // End while loop

		System.out.println("Program Ended.");

	} // End main line

} // End class
