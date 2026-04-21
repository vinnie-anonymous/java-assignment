import java.util.Scanner;

/**
 * Question 4(c): do-while Loop - Menu Driven Program
 * Displays calculator menu repeatedly until user chooses Exit
 * Performs addition, subtraction, multiplication, division
 * Handles division by zero with appropriate message
 */
public class MenuDrivenCalculator {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Variable declarations
        int choice;
        double num1, num2, result;
        
        // Display welcome message
        displayWelcomeMessage();
        
        // do-while loop - shows menu at least once and repeats until exit
        do {
            // Display menu
            displayMenu();
            
            // Get user choice with validation
            System.out.print("Enter your choice (1-5): ");
            while (!scanner.hasNextInt()) {
                System.out.print("❌ Invalid input! Please enter a number (1-5): ");
                scanner.next(); // Clear invalid input
            }
            choice = scanner.nextInt();
            
            // Process user choice
            if (choice >= 1 && choice <= 4) {
                // Get two numbers for calculation
                System.out.println("\n--- Enter the numbers ---");
                System.out.print("Enter first number: ");
                while (!scanner.hasNextDouble()) {
                    System.out.print("❌ Invalid! Enter a number: ");
                    scanner.next();
                }
                num1 = scanner.nextDouble();
                
                System.out.print("Enter second number: ");
                while (!scanner.hasNextDouble()) {
                    System.out.print("❌ Invalid! Enter a number: ");
                    scanner.next();
                }
                num2 = scanner.nextDouble();
                
                // Perform calculation based on choice
                System.out.println("\n📊 Result:");
                System.out.println("----------------------------------------");
                
                switch (choice) {
                    case 1:
                        result = num1 + num2;
                        System.out.printf("%.2f + %.2f = %.2f\n", num1, num2, result);
                        break;
                    case 2:
                        result = num1 - num2;
                        System.out.printf("%.2f - %.2f = %.2f\n", num1, num2, result);
                        break;
                    case 3:
                        result = num1 * num2;
                        System.out.printf("%.2f × %.2f = %.2f\n", num1, num2, result);
                        break;
                    case 4:
                        // Handle division by zero
                        if (num2 == 0) {
                            System.out.println("❌ ERROR: Division by zero is not allowed!");
                            System.out.println("   Please enter a non-zero divisor.");
                        } else {
                            result = num1 / num2;
                            System.out.printf("%.2f ÷ %.2f = %.2f\n", num1, num2, result);
                        }
                        break;
                }
                System.out.println("----------------------------------------");
                
                // Pause before showing menu again
                System.out.println("\n✅ Calculation completed!");
                
            } else if (choice == 5) {
                System.out.println("\n👋 Thank you for using the calculator!");
                System.out.println("   Goodbye!");
            } else {
                System.out.println("\n❌ Invalid choice! Please enter 1, 2, 3, 4, or 5.");
                System.out.println("   Please try again.");
            }
            
            // Add spacing between menu displays
            if (choice != 5) {
                System.out.println("\n" + "=".repeat(50));
            }
            
        } while (choice != 5);  // Continue until user chooses Exit
        
        scanner.close();
    }
    
    // Method to display welcome message
    public static void displayWelcomeMessage() {
        System.out.println("\n╔════════════════════════════════════════════════╗");
        System.out.println("║         WELCOME TO SIMPLE CALCULATOR          ║");
        System.out.println("║         Your reliable calculation tool        ║");
        System.out.println("╚════════════════════════════════════════════════╝");
    }
    
    // Method to display menu options
    public static void displayMenu() {
        System.out.println("\n┌───────────────────────────────────────┐");
        System.out.println("│         SIMPLE CALCULATOR MENU        │");
        System.out.println("├───────────────────────────────────────┤");
        System.out.println("│   1. Addition                         │");
        System.out.println("│   2. Subtraction                      │");
        System.out.println("│   3. Multiplication                   │");
        System.out.println("│   4. Division                         │");
        System.out.println("│   5. Exit                             │");
        System.out.println("└───────────────────────────────────────┘");
    }
}