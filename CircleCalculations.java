import java.util.Scanner;

/**
 * Question 2(a): Arithmetic Operators
 * Calculates circle properties (diameter, circumference, area) from radius input
 * Demonstrates arithmetic operators, Math.PI, Math.pow(), and formatted output
 */
public class CircleCalculations {
    public static void main(String[] args) {
        // Create Scanner object for console input
        Scanner scanner = new Scanner(System.in);
        
        // 1. Accept radius from user
        System.out.print("Enter the radius of the circle: ");
        double radius = scanner.nextDouble();
        
        // 2. Calculate circle properties using arithmetic operators
        double diameter = 2 * radius;                    // Diameter = 2 × radius
        double circumference = 2 * Math.PI * radius;     // Circumference = 2 × π × radius
        double area = Math.PI * Math.pow(radius, 2);     // Area = π × radius²
        
        // 3. Display results with 2 decimal places using printf()
        System.out.println("\n=== Circle Calculations ===");
        System.out.printf("Radius:          %.2f units\n", radius);
        System.out.printf("Diameter:        %.2f units\n", diameter);
        System.out.printf("Circumference:   %.2f units\n", circumference);
        System.out.printf("Area:            %.2f square units\n", area);
        
        // Alternative formatted output with aligned columns
        System.out.println("\n--- Detailed Results ---");
        System.out.printf("%-15s: %8.2f %s\n", "Diameter", diameter, "units");
        System.out.printf("%-15s: %8.2f %s\n", "Circumference", circumference, "units");
        System.out.printf("%-15s: %8.2f %s\n", "Area", area, "sq units");
        
        // Close scanner
        scanner.close();
    }
}