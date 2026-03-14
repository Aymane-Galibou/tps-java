package TPFOLDER;

import java.util.Scanner;

public class Calcul {
    public static void main(String args[]) {

        double a;
        double b;
        char op;
        double result = 0;
        boolean success = true;
        Scanner clavier = new Scanner(System.in);

        System.out.print("Type the First operand : ");
        a = clavier.nextDouble();

        System.out.print("Type the Second operand : ");
        b = clavier.nextDouble();

        System.out.print("which operation Do You want :");
        op = clavier.next().charAt(0);

        switch (op) {
            case '+':
                result = a + b;
                break;
            case '-':
                result = a - b;
                break;
            case '*':
                result = a * b;
                break;
            case '/':
                if (b != 0) {
                    result = a / b;
                } else {
                    System.out.println("Error: Cannot divide by zero.");
                    success = false;
                }
                break;
            default:
                success = false;
                System.out.println("The operation " + op + " is not defined");

        }
        if (success) {
            System.out.printf("The result is %.2f ", result);
        }

    }

}
