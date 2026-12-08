
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int round = 1;
        int totalWins = 0;

        System.out.println("================================");
        System.out.println("     NUMBER GUESSING GAME");
        System.out.println("================================");

        boolean playAgain = true;

        while (playAgain) {

            // Difficulty selection
            System.out.println("\nSelect Difficulty Level:");
            System.out.println("1. Easy   (1 - 50)  - 10 Attempts");
            System.out.println("2. Medium (1 - 100) - 7 Attempts");
            System.out.println("3. Hard   (1 - 200) - 5 Attempts");

            int maxNumber = 100;
            int maxAttempts = 7;

            System.out.print("\nEnter your choice (1-3): ");
            int difficulty = sc.nextInt();

            switch (difficulty) {

                case 1:
                    maxNumber = 50;
                    maxAttempts = 10;
                    System.out.println("Easy Mode Selected!");
                    break;

                case 2:
                    maxNumber = 100;
                    maxAttempts = 7;
                    System.out.println("Medium Mode Selected!");
                    break;

                case 3:
                    maxNumber = 200;
                    maxAttempts = 5;
                    System.out.println("Hard Mode Selected!");
                    break;

                default:
                    System.out.println("Invalid choice! Medium mode selected.");
                    maxNumber = 100;
                    maxAttempts = 7;
            }

            // Generate random number
            int number = random.nextInt(maxNumber) + 1;

            int attempts = 0;
            boolean guessedCorrectly = false;

            System.out.println("\nRound " + round);
            System.out.println("Guess a number between 1 and " + maxNumber);
            System.out.println("You have " + maxAttempts + " attempts.");

            // Guessing loop
            while (attempts < maxAttempts) {

                System.out.print("\nEnter your guess: ");
                int guess = sc.nextInt();

                // Validate user input
                if (guess < 1 || guess > maxNumber) {
                    System.out.println("Please enter a number between 1 and " + maxNumber);
                    continue;
                }

                attempts++;

                // Display attempt counter
                System.out.println("Attempts used: " + attempts);
                System.out.println("Attempts remaining: "
                        + (maxAttempts - attempts));

                // Check the guess
                if (guess > number) {
                    System.out.println("Too High!");
                }
                else if (guess < number) {
                    System.out.println("Too Low!");
                }
                else {
                    System.out.println("Correct! You guessed the number!");
                    guessedCorrectly = true;
                    totalWins++;
                    break;
                }
            }

            // Display losing message
            if (!guessedCorrectly) {
                System.out.println("\nYou Lost!");
                System.out.println("The correct number was: " + number);
            }

            // Round summary
            System.out.println("\n---------- ROUND SUMMARY ----------");
            System.out.println("Round: " + round);

            if (guessedCorrectly) {
                System.out.println("Guessed in " + attempts + " attempts.");
            }
            else {
                System.out.println("You couldn't guess the number.");
            }

            System.out.println("Total wins: " + totalWins);

            // Play again option
            System.out.print("\nDo you want to play again? (yes/no): ");
            String choice = sc.next();

            if (choice.equalsIgnoreCase("yes")) {
                round++;
            }
            else {
                playAgain = false;
            }
        }

        // Final summary
        System.out.println("\n================================");
        System.out.println("       THANK YOU FOR PLAYING!");
        System.out.println("Total rounds played: " + round);
        System.out.println("Total rounds won: " + totalWins);
        System.out.println("================================");

        sc.close();
    }
}
