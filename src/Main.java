import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // overloaded methods = methods that share the same name.
        //                      but different parameters
        //                      signature = name + parameters

        String pizza = bakePizza("flat bread", "mozzarella");
        System.out.println(pizza);
    }
    static double add(double a, double b){
        return a + b;
    }
    static double add(double a, double b, double c){
        return a + b;
    }
    static String bakePizza(String bread){
        return bread + " pizza";
    }
    static String bakePizza(String bread, String cheese) {
        return cheese + " " + bread + " " + " pizza";
    }

    // SO OVERALL, methods can share the same name, but they need to have different list of parameters.
    // A method's name + its parameteres = a unique method signature, which arne't shared.
}
