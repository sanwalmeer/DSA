package DSA;

import java.util.Scanner;

public class calculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error found! Not division by zero");
            return -1;
        } else {
            return a / b;
        }
    }

    public double Multiplication(double a, double b) {
        return a * b;
    }

}

class Test {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        calculator cal = new calculator();
        int choice;
        double a, b, result;
        do {
            System.out.println("\n===== Calculator Menu =====");
            System.out.println("Press 1 for Add");
            System.out.println("Press 2 for Subtract");
            System.out.println("Press 3 for Multiplication");
            System.out.println("Press 4 for Division");
            System.out.println("Press 5 for Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter first number: ");
                a = sc.nextDouble();
                System.out.print("Enter second number: ");
                b = sc.nextDouble();
                switch (choice) {
                    case 1:
                        result = cal.add(a, b);
                        System.out.println("Result: " + result);
                        break;
                    case 2:
                        result = cal.subtract(a, b);
                        System.out.println("Result: " + result);
                        break;
                    case 3:
                        result = cal.Multiplication(a, b);
                        System.out.println("Result: " + result);
                        break;
                    case 4:
                        result = cal.divide(a, b);
                        System.out.println("Result: " + result);
                        break;
                }
            } else if (choice == 5) {
                System.out.println("Exiting the calculator.");
            } else {
                System.out.println("Invalid input. Try again.");
            }
        } while (choice != 5);
        sc.close();
    }
}
