import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // while loop = repeat some code forever; WHILE some condition remains true.

        Scanner scanner = new Scanner(System.in);

        String name = "";

        while (name.isEmpty()){
            System.out.print("Enter your name: ");
            name = scanner.nextLine();
        }
        System.out.printf("Hello %s", name);

        scanner.close();

    }
}
