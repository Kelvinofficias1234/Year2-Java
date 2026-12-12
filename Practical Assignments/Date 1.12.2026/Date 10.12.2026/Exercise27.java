import java.util.Scanner;

public class Exercise27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int secret = 7;
        int guess;
        do {
            System.out.print("Guess the secret number: ");
            guess = sc.nextInt();
            if (guess < secret) {
                System.out.println("Too low!");
            } else if (guess > secret) {
                System.out.println("Too high!");
            }
        } while (guess != secret);
        System.out.println("Correct! You guessed it.");
        sc.close();
    }
}
