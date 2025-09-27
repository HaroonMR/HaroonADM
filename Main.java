 import java.util.Scanner;

class Main {
    public static void main(String args[]) {
        int a, b, c, d;
        double e, f;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a, b, c values:");

        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();

        System.out.println("Entered values are a = " + a + ", b = " + b + ", c = " + c);

        d = (b * b) - (4 * a * c);

        if (d < 0) {
            System.out.println("No real roots");
        } else {
            e = (-b + Math.sqrt(d)) / (2.0 * a);
            f = (-b - Math.sqrt(d)) / (2.0 * a);
            System.out.println("Roots are " + e + " and " + f);
        }
    }
}
