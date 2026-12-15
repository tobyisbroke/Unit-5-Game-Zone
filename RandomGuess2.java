import java.util.Random;
import java.util.Scanner;

public class RandomGuess2 {

    public static void main(String[] args) {
        final int LOW = 1;
        final int HIGH = 10;

        Random generator = new Random();
        int secret = generator.nextInt(HIGH - LOW + 1) + LOW;

        Scanner input = new Scanner(System.in);
        System.out.print("Guess a number between " + LOW + " and " + HIGH + " >> ");
        int guess = input.nextInt();

        if (guess == secret) {
            System.out.println("Correct! The number was " + secret);
        } else if (guess > secret) {
            System.out.println("Your guess was too high. The number was " + secret);
        } else {
            System.out.println("Your guess was too low. The number was " + secret);
        }
        input.close();
    }
}