import java.util.Scanner;

public class EvenNumberSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sum = 0;

        for (int i = 2; i <= 20; i = i + 2) {
            sum = sum + i;
        }

        System.out.println("Sum of even numbers = " + sum);
    }
}