import java.util.Scanner;

public class MultiplicationWithoutOperator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first positive number: ");
        int a = sc.nextInt();

        System.out.print("Enter second positive number: ");
        int b = sc.nextInt();

        int result = 0;

        for (int i = 1; i <= b; i++) {
            result = result + a;
        }

        System.out.println("Multiplication = " + result);
    }
}