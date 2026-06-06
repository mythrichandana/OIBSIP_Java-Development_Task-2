import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        int number = r.nextInt(100) + 1;
        int guess, attempts = 0;

        System.out.println("NUMBER GUESSING GAME");
        System.out.println("Guess a number between 1 to 100");

        do {

            System.out.print("Enter your guess: ");
            guess = sc.nextInt();

            attempts++;

            if (guess > number) {
                System.out.println("Too High");
            }

            else if (guess < number) {
                System.out.println("Too Low");
            }

            else {
                System.out.println("Correct Number!");
                System.out.println("Attempts Taken: " + attempts);
            }

        } while (guess != number);

        sc.close();
    }
}