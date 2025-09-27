import java.util.Scanner;

public class Fibonacci {

    // Recursive method
    static int recursiveFib(int n) {
        if (n <= 2)
            return 1;
        else
            return recursiveFib(n - 1) + recursiveFib(n - 2);
    }

    // Iterative method
    static int iterativeFib(int n) {
        if (n <= 2)
            return 1;
        int a = 1, b = 1, c = 0;
        for (int i = 3; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return c;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();

        // Using recursive method
        System.out.println("\nFibonacci series (Recursive):");
        for (int i = 1; i <= n; i++) {
            System.out.print(recursiveFib(i) + " ");
        }

        // Using iterative method
        System.out.println("\n\n" + n + "th Fibonacci number (Iterative): " + iterativeFib(n));

        sc.close();
    }
}
