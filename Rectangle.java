  import java.util.Scanner;

public class Rectangle {
    // Data fields
    private double length;
    private double width;
    private double area;
    private String color;

    // Method to input values from the user
    public void inputValues() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter length: ");
        length = scanner.nextDouble();

        System.out.print("Enter width: ");
        width = scanner.nextDouble();
        scanner.nextLine(); // consume the leftover newline

        System.out.print("Enter color: ");
        color = scanner.nextLine();

        // Calculate area
        area = length * width;
    }

    // Method to display rectangle details
    public void displayDetails() {
        System.out.println("\nRectangle Details:");
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Area: " + area);
        System.out.println("Color: " + color);
    }

    // Main method
    public static void main(String[] args) {
        Rectangle rect = new Rectangle();
        rect.inputValues();
        rect.displayDetails();
    }
}