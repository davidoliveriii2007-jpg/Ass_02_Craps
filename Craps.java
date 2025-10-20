import java.util.Random;
import java.util.Scanner;

public class Craps {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rnd = new Random();
        boolean playAgain = true;

        System.out.println("Welcome to the Craps Game!\n");

        while (playAgain) {
            int die1 = rnd.nextInt(6) + 1;
            int die2 = rnd.nextInt(6) + 1;
            int sum = die1 + die2;

            System.out.println("You rolled: " + die1 + " + " + die2 + " = " + sum);

            if (sum == 2 || sum == 3 || sum == 12) {
                System.out.println("Craps! You lose!\n");
            } else if (sum == 7 || sum == 11) {
                System.out.println("Natural! You win!\n");
            } else {
                int point = sum;
                System.out.println("Point is set to: " + point);
                boolean rolling = true;

                while (rolling) {
                    die1 = rnd.nextInt(6) + 1;
                    die2 = rnd.nextInt(6) + 1;
                    sum = die1 + die2;

                    System.out.println("You rolled: " + die1 + " + " + die2 + " = " + sum);

                    if (sum == point) {
                        System.out.println("You made your point! You win!\n");
                        rolling = false;
                    } else if (sum == 7) {
                        System.out.println("Rolled a 7! You lose!\n");
                        rolling = false;
                    } else {
                        System.out.println("Trying for point...\n");
                    }
                }
            }

            System.out.print("Would you like to play again? (Y/N): ");
            String response = input.nextLine().trim().toLowerCase();

            if (!response.equals("y")) {
                playAgain = false;
                System.out.println("\nThanks for playing Craps! Goodbye!");


            }
        }

        input.close();
    }
}
