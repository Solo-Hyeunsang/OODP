import java.util.Scanner;

public class Task07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double principal = scanner.nextDouble();

        System.out.print("Enter rate of interest (%): ");
        double rate = scanner.nextDouble();

        System.out.print("Enter time period (years): ");
        double time = scanner.nextDouble();

        double interest = (principal * rate * time) / 100.0;
        System.out.println("Simple interest: " + interest);

        scanner.close();
    }
}
