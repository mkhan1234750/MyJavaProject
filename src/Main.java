import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // && = AND, needs all conditions to be true
        // || = OR, only needs one true condition
        // ! = NOT, opposites

        double temp = -10;
        boolean isSunny = false;



        if(temp <= 30 && temp >= 0 && isSunny){
            System.out.println("The weather is GOOD 👍");
            System.out.println("It is sunny outside");
        }
        else if(temp <= 30 && temp >= 0 && !isSunny){
            System.out.println("The weather is rubbish");
            System.out.println("It is cloudy outside");
        }
        else if(temp >= 30 || temp < 0){
            System.out.println("The weather is BAD");
        }

    }
}
