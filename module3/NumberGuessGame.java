import java.util.Scanner;
import java.util.Random;

public class NumberGuessGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int number = rand.nextInt(100) + 1; // 1 to 100
        int guess;

        do {
            System.out.print("Guess number (1-100): ");
            guess = sc.nextInt();

            if (guess > number)
                System.out.println("Too High");
            else if (guess < number)
                System.out.println("Too Low");
            else
                System.out.println("Correct! You Win");

        } while (guess != number);

        sc.close();
    }
}
