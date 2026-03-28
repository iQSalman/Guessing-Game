package project;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    static int bestScore = Integer.MAX_VALUE;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        do {
            playGame(scanner);
            System.out.print("\nPlay again? (y/n): ");
        } while (scanner.next().equalsIgnoreCase("y"));

        System.out.println("Thanks for playing! Best score: " + 
            (bestScore == Integer.MAX_VALUE ? "N/A" : bestScore + " attempts"));
        scanner.close();
    }

    static void playGame(Scanner scanner) {
        System.out.println("\nChoose difficulty:  1) Easy (1-50)  2) Medium (1-100)  3) Hard (1-200)");
        int level = scanner.nextInt();

        int max      = (level == 1) ? 50  : (level == 2) ? 100 : 200;
        int maxTries = (level == 1) ? 8   : (level == 2) ? 10  : 12;
        int secret   = new Random().nextInt(max) + 1;
        int tries    = 0;
        boolean won  = false;

        System.out.println("Guess a number between 1 and " + max + " — " + maxTries + " attempts.");

        while (tries < maxTries) {
            System.out.print("Guess: ");
            int guess = scanner.nextInt();
            tries++;

            if (guess == secret) {
                System.out.println("Correct! Found in " + tries + " attempt(s).");
                if (tries < bestScore) {
                    bestScore = tries;
                    System.out.println("New best score!");
                }
                won = true;
                break;
            } else if (guess > secret) {
                System.out.println("Too high! " + (maxTries - tries) + " left.");
            } else {
                System.out.println("Too low!  " + (maxTries - tries) + " left.");
            }
        }

        if (!won) {
            System.out.println("Game over! The number was: " + secret);
        }
    }
}