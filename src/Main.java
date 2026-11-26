import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // method (basically a function in python) = a block of reusable code that is executed when u call it ()

        int age = 18;

        if (ageCheck(age)){
            System.out.println("You are eligible");
        }
        else {
            System.out.println("You must be 18 or older to sign up.");
        }

        double result1 = square(3);
        System.out.println(result1);

        double result2 = cube(7);
        System.out.println(result2);

        String fullName = getFullName("Mehtaab", "Khan");
        System.out.println(fullName);
    }
    static void happyBirthday(String name, int age){         // this is how u make method in java
        System.out.println("Happy birthday to you!");
        System.out.printf("Happy birthday dear %s\n", name);
        System.out.printf("You are %d years old\n", age);
        System.out.println("Happy birthday to you!\n");
    }
    static double square(double number) {
        return number * number;
    }
    static double cube(double number){
        return number * number * number;
    }
    static String getFullName(String first, String last){
        return first + " " + last;
    }
    static boolean ageCheck(int age){
        if (age >= 18){
            return true;
        }
        else {
            return false;
        }
    }
}
