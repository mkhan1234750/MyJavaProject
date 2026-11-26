import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int guess;
        int attempts = 0;

        int min = 1;
        int max = 100;

        int randomNumber = random.nextInt(min, max+1);

        System.out.println("Number Guessing Game");
        System.out.printf("Guess a number between %d-%d", min, max);

        do {
            System.out.println("Enter a number: ");
            guess = scanner.nextInt();
            attempts++;

            if(guess < randomNumber){
                System.out.println("TOO LOW. TRY AGAIN");
            }
            else if(guess > randomNumber){
                System.out.println("TOO HIGH. TRY AGAIN");
            }
            else {
                System.out.printf("CORRECT! The number was %d", randomNumber);
                System.out.printf("\nThe number of attempts: %d", attempts);
            }

        }while(guess != randomNumber);

        scanner.close();
    }
}
