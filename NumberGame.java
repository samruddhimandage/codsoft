import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        boolean playAgain = true;

        while (playAgain) {

            int target = random.nextInt(100) + 1;
            int attemptsLeft = 7;
            boolean guessed = false;

            System.out.println("\nGuess the number between 1 and 100");

            while (attemptsLeft > 0) {

                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();

                if (guess == target) {
                    guessed = true;
                    score++;
                    System.out.println("Correct! You guessed it.");
                    break;
                }

                if (guess > target) {
                    System.out.println("Too high.");
                } else {
                    System.out.println("Too low.");
                }

                attemptsLeft--;
                System.out.println("Attempts left: " + attemptsLeft);
            }

            if (!guessed) {
                System.out.println("Number was: " + target);
            }

            System.out.println("Score: " + score);
            System.out.print("Play again? (yes/no): ");
            String choice = sc.next();

            playAgain = choice.equalsIgnoreCase("yes");
        }

        System.out.println("Final Score: " + score);
    }
}