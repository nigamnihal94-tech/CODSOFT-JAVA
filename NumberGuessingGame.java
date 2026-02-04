import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);
        Random randomGenerator = new Random();

        System.out.println("==========================================");
        System.out.println("      Welcome to the Mystery Number Game  ");
        System.out.println("==========================================");

        int totalScore = 0;
        int roundNumber = 1;
        boolean keepPlaying = true;

        // Loop for handling multiple rounds
        while (keepPlaying) {
            System.out.println("\n--- Round " + roundNumber + " ---");

            // Step 1: Generate a random number between 1 and 100
            int mysteryNumber = randomGenerator.nextInt(100) + 1;

            // Step 5: Limit the number of attempts (e.g., 7 attempts per round)
            int attemptsLeft = 7;
            boolean roundWon = false;

            System.out.println("I have picked a number between 1 and 100.");
            System.out.println("You have " + attemptsLeft + " attempts to guess it!");

            // Loop for the actual guessing logic
            while (attemptsLeft > 0) {
                System.out.print("\nEnter your guess: ");
                int userGuess = inputScanner.nextInt();

                // Step 3: Compare guess
                if (userGuess == mysteryNumber) {
                    System.out.println("🎉 Correct! You guessed it!");

                    // Step 7: Score calculation (Points based on how many attempts you saved)
                    int pointsEarned = attemptsLeft * 10;
                    totalScore += pointsEarned;
                    System.out.println("You earned " + pointsEarned + " points this round.");
                    roundWon = true;
                    break; // Exit the guessing loop since they won
                } else if (userGuess > mysteryNumber) {
                    System.out.println("Too High! Try going lower.");
                } else {
                    System.out.println("Too Low! Try going higher.");
                }

                attemptsLeft--; // Decrease attempts
                if (attemptsLeft > 0) {
                    System.out.println("Attempts remaining: " + attemptsLeft);
                } else {
                    System.out.println("❌ Out of attempts! The number was: " + mysteryNumber);
                }
            }

            System.out.println("Current Total Score: " + totalScore);

            // Step 6: Option to play again
            System.out.print("\nDo you want to play another round? (yes/no): ");
            String userResponse = inputScanner.next();

            // Check if user types "no" or "n" (ignoring capitalization)
            if (userResponse.equalsIgnoreCase("no") || userResponse.equalsIgnoreCase("n")) {
                keepPlaying = false;
            } else {
                roundNumber++;
            }
        }

        System.out.println("\n==========================================");
        System.out.println("   Game Over! Final Score: " + totalScore);
        System.out.println("==========================================");

        inputScanner.close();
    }
}