package thirdtrial;
import java.util.*;

public class madlibs {
	
	public static void main(String[] args) {
		// MAD LIBS GAME
		
// create scanner object within the scope of the game method
		Scanner scanner = new Scanner(System.in);
// declare all of the words you will take from user as input
		String adjective1;
		String noun1;
		String adjective2;
		String verb1;
		String adjective3;
// Prompt the user to enter an input for the first empty space
		System.out.println("Enter an adjective: ");
// Take input and assign it to the first empty space variable
		adjective1 = scanner.nextLine();
// Do the same for all other empty spaces
		System.out.println("Enter a noun: ");
		noun1 = scanner.nextLine();

		System.out.println("Enter an adjective: ");
		adjective2 = scanner.nextLine();
		
		System.out.println("Enter a verb: ");
		verb1 = scanner.nextLine();
		
		System.out.println("Enter an adjective: ");
		adjective3 = scanner.nextLine();
// Print out the lines
		System.out.println("Today I went to a " + adjective1 + " zoo. ");
		System.out.println("In an exhibit, I saw a " + noun1 + ".");
		System.out.println(noun1 + " was " + adjective2 +" and " + verb1 + "!");
		System.out.println("I was " + adjective3 + "!");

scanner.close();
	}
}

