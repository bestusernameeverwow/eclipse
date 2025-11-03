import java.util.Scanner;

public class projec {

	public static void main(String[] args) {
		Scanner game = new Scanner(System.in);
		
		
		System.out.println("Please enter your name."); // Asking your name to use in game
		String name = game.next();

		
		System.out.println("Your name is " + name + " Welcome!" + " 1 - Continue"); // Asks if it's right
		
		int correction = game.nextInt();
		
		if (correction == 1) { // Gives you the option to start
			System.out.println("Welcome " + name + "!" + " 1 = Start, 2 = Quit");
		}
		
		int gamestarts = game.nextInt();
		
		if (gamestarts == 1) {
			
			System.out.println(name + " You woke up at 5am... It's August 14 2020, and it's the first day of your senior year and you have 20 minutes to get ready. You can either choose to wake up and go or go back to bed. What will you choose?" + " 1 - Wake up and go to the bus, 2 - Stay in bed and go back to sleep 3 - Get up and drive instead, 4 - Get up, get breakfast, and stay home, 5 - Get up, eat breakfast, and drive"); // Asks if it's right
			
		}
		else if (gamestarts == 2) {
			
			System.out.println("Bai Bai"); // Just says bye
			
		}
		
		int decision = game.nextInt();
		
		if (decision == 1) {
			
			System.out.println("You Woke up... What will you do?" + " 1 - Get Dressed, 2 - Quickly eat breakfast");
		}
		}
	
}
