import java.util.Random;
import java.util.Scanner;
import java.util.InputMismatchException;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(100) + 1;
        int attempts = 0;

        System.out.println("NUMBER GUESSING GAME");
        System.out.println("Guess a number between 1 and 100.");

        while (true) {

            System.out.print("\nEnter your guess: ");

          int guess;
            
            try {
                guess = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Enter a whole number.");
                sc.next();
                continue;
            }

           if (guess < 1 || guess > 100) {
                System.out.println("Please enter a number between 1 and 100.");
                continue;
            }

            attempts++;

            if (guess < secretNumber) {
                System.out.println("Too Low! Try a bigger number.");
            }
            else if (guess > secretNumber) {
                System.out.println("Too High! Try a smaller number.");
            }
            else {
                System.out.println("Congratulations! You guessed correctly.");
                System.out.println("Correct number: " + secretNumber);
                System.out.println("Total attempts: " + attempts);
                break;
            }
        }

        sc.close();
    }
}
