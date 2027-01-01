import java.util.Scanner;

public class SeriesSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x: ");
        int x = sc.nextInt();

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        double sum = 1;
        double power = 1;

        for (int i = 1; i <= n; i++) {
            power = power * x;
            sum = sum + (power / i);
        }

        System.out.println("Sum = " + sum);
    }
}
