import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MenuCalculator {
    public static void main(String[] args) {
        showMenu();
    }
    public static void showMenu() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Menu");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("Choose");
        int choice = sc.nextInt();
        System.out.println("Enter the first number");
        int num1 = sc.nextInt();
        System.out.println("Enter the second number");
        int num2 = sc.nextInt();
        int result = 0;
        if (choice == 1) {
            result = num1 + num2;
        }
        else if (choice == 2) {
            result = num1 - num2;
        }
        else if (choice == 3) {
            result = num1 * num2;
        }
        else if (choice == 4) {
            result = num1 / num2;
        }
        else {
            System.out.println("Wrong choice");
            return;
        }
        System.out.println(result);
    }
    public static double add(int num1, int num2) {
        return num1 + num2;
    }
    public static double subtract(int num1, int num2) {
        return num1 - num2;
    }
    public static double multiplication(int num1, int num2) {
        return num1 * num2;
    }
    public static double division(int num1, int num2) {
        return num1 / num2;
    }


    }

