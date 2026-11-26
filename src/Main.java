import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        // FOR LOOP = execute some code for a CERTAIN amount of times

        Scanner scanner = new Scanner(System.in);

        System.out.print("How many secnods do u want: ");
        int start = scanner.nextInt();

        System.out.println("Starting countdown...");
        for (int i = start; i > 0; i--){
            System.out.println(i);
            Thread.sleep(1000);
        }

        System.out.println("MISSION FAILED. BETTER LUCK NEXT TIME.");
    }
}
