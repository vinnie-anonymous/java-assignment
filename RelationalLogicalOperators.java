import java.util.Scanner;

/**
 * Question 2(b): Relational and Logical Operators
 * Demonstrates relational operators (>, <, ==) and logical operators (&&, ||)
 * Compares two integers and checks even/positive conditions
 */
public class RelationalLogicalOperators {
    public static void main(String[] args) {
        // Create Scanner object for console input
        Scanner scanner = new Scanner(System.in);
        
        // 1. Accept two integers from the user
        System.out.print("Enter the first integer: ");
        int num1 = scanner.nextInt();
        
        System.out.print("Enter the second integer: ");
        int num2 = scanner.nextInt();
        
        // Display input values for reference
        System.out.println("\n=== Input Values ===");
        System.out.println("First number: " + num1);
        System.out.println("Second number: " + num2);
        
        System.out.println("\n=== Relational Operator Results ===");
        
        // 2a. Check if first number is greater than second using (>)
        if (num1 > num2) {
            System.out.println(num1 + " is GREATER THAN " + num2);
        } else {
            System.out.println(num1 + " is NOT greater than " + num2);
        }
        
        // 2b. Check if first number is less than second using (<)
        if (num1 < num2) {
            System.out.println(num1 + " is LESS THAN " + num2);
        } else {
            System.out.println(num1 + " is NOT less than " + num2);
        }
        
        // 2c. Check if first number is equal to second using (==)
        if (num1 == num2) {
            System.out.println(num1 + " is EQUAL TO " + num2);
        } else {
            System.out.println(num1 + " is NOT equal to " + num2);
        }
        
        System.out.println("\n=== Logical Operator Results ===");
        
        // 2d. Check if both numbers are even using logical AND (&&)
        boolean isNum1Even = (num1 % 2 == 0);
        boolean isNum2Even = (num2 % 2 == 0);
        
        if (isNum1Even && isNum2Even) {
            System.out.println("Both numbers (" + num1 + " and " + num2 + ") are EVEN ✓");
        } else {
            System.out.println("NOT both numbers are even:");
            if (!isNum1Even) System.out.println("  - " + num1 + " is odd");
            if (!isNum2Even) System.out.println("  - " + num2 + " is odd");
        }
        
        // 2e. Check if at least one number is positive using logical OR (||)
        boolean isNum1Positive = (num1 > 0);
        boolean isNum2Positive = (num2 > 0);
        
        if (isNum1Positive || isNum2Positive) {
            System.out.println("At least one number is POSITIVE ✓");
            if (isNum1Positive && isNum2Positive) {
                System.out.println("  - Both numbers are positive");
            } else if (isNum1Positive) {
                System.out.println("  - Only " + num1 + " is positive");
            } else {
                System.out.println("  - Only " + num2 + " is positive");
            }
        } else {
            System.out.println("Neither number is positive (both are zero or negative)");
        }
        
        // Bonus: Summary table for better visualization
        System.out.println("\n=== Summary Table ===");
        System.out.println("┌────────────┬────────────┬──────────────┐");
        System.out.println("│ Comparison │  Result    │  Operator    │");
        System.out.println("├────────────┼────────────┼──────────────┤");
        System.out.printf("│ %d > %d   │ %-10s │ >            │\n", num1, num2, (num1 > num2));
        System.out.printf("│ %d < %d   │ %-10s │ <            │\n", num1, num2, (num1 < num2));
        System.out.printf("│ %d == %d  │ %-10s │ ==           │\n", num1, num2, (num1 == num2));
        System.out.printf("│ Both even  │ %-10s │ &&           │\n", (isNum1Even && isNum2Even));
        System.out.printf("│ Any pos    │ %-10s │ ||           │\n", (isNum1Positive || isNum2Positive));
        System.out.println("└────────────┴────────────┴──────────────┘");
        
        // Close scanner
        scanner.close();
    }
}