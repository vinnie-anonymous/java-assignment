import java.util.Scanner;

/**
 * Question 1: Basic Input and Output using Scanner
 * Demonstrates console input/output with different data types
 */
public class BasicInputOutput {
    public static void main(String[] args) {
        // Create Scanner object to read input from console
        Scanner scanner = new Scanner(System.in);
        
        // 1. Prompt user for full name (String with spaces)
        System.out.print("Enter your full name: ");
        String fullName = scanner.nextLine();  // Reads entire line including spaces
        
        // 2. Prompt user for age (integer)
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();  // Reads integer value
        
        // 3. Prompt user for height in meters (decimal number)
        System.out.print("Enter your height in meters: ");
        double height = scanner.nextDouble();  // Reads decimal value
        
        // 4. Display welcome message with entered information
        System.out.println("\n=== Welcome Message ===");
        System.out.println("Hello " + fullName + "!");
        System.out.println("You are " + age + " years old.");
        System.out.println("Your height is " + height + " meters.");
        
        // Optional: Additional formatted output for better presentation
        System.out.printf("Welcome, %s (%d years old, %.2fm tall)!%n", 
                          fullName, age, height);
        
        // Close scanner to prevent resource leak
        scanner.close();
    }
}