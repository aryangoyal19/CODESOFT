import java.util.Scanner;
import java.util.Random;

public class numbergame {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        char choice;
        System.out.println("======================================");
        System.out.println("      NUMBER GUESSING GAME");
        System.out.println("======================================");

        do {

            int randomNumber = random.nextInt(100) + 1;
            int attempts = 0;
            boolean guessed = false;

            System.out.println("Welcome to Number Guessing Game!");
            System.out.println("Guess a number between 1 and 100");

            while (attempts < 10) {

                System.out.print("Enter your guess: ");
                int userGuess = sc.nextInt();

                attempts++;

                if (userGuess == randomNumber) {
                    guessed = true;
                    System.out.println("Congratulations! You guessed the correct number.");
                    System.out.println("Attempts: " + attempts);
                    break;
                } else if (userGuess > randomNumber) {
                    System.out.println("Too High!");
                } else {
                    System.out.println("Too Low!");
                }

            }
            if (!guessed) {
                System.out.println("Game Over!");
                System.out.println("The correct number was: " + randomNumber);
            }
            System.out.print("\nDo you want to play again? (Y/N): ");
            choice = sc.next().charAt(0);

        } while (choice == 'Y' || choice == 'y');

        System.out.println("\n======================================");
        System.out.println("Thank you for playing!");
        System.out.println("======================================");

        sc.close();
    }

}