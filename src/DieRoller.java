import java.util.Random;
import java.util.Scanner;

public class DieRoller {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        for (String playAgain = "y"; playAgain.equalsIgnoreCase("y"); ) {

            System.out.printf("%-14s%-14s%-14s%-14s%-14s%n", "Roll", "Die1", "Die2", "Die3", "Sum");
            System.out.println("----------------------------------------------------------------------");

            boolean isTriple = false;

            for (int rollCount = 1; !isTriple; rollCount++) {

                int die1 = random.nextInt(6) + 1;
                int die2 = random.nextInt(6) + 1;
                int die3 = random.nextInt(6) + 1;
                int sum = die1 + die2 + die3;

                System.out.printf("%-14d%-14d%-14d%-14d%-14d%n", rollCount, die1, die2, die3, sum);


                if (die1 == die2 && die2 == die3) {
                    isTriple = true;
                }
            }

            System.out.println("\nYou got a triple!");
            System.out.print("Would you like to play again? (y/n): ");
            playAgain = scanner.nextLine();
            System.out.println();
        }

        System.out.println("Thanks for playing! Goodbye.");
    }
}
