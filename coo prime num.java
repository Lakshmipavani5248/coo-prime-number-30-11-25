import java.util.Scanner;

public class CoPrimeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        if (gcd(a, b) == 1) {
            System.out.println(a + " and " + b + " are Co-Prime numbers.");
        } else {
            System.out.println(a + " and " + b + " are NOT Co-Prime numbers.");
        }
    }

    // Function to find GCD using Euclid's algorithm
    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
