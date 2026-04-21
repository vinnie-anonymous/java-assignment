import java.util.Scanner;

/**
 * Question 2(c): Remainder Operator (Modulus)
 * Demonstrates the % operator to check even/odd, divisibility by 5,
 * and find remainder when divided by 3
 */
public class ModulusOperator {
    public static void main(String[] args) {
        // Create Scanner object for console input
        Scanner scanner = new Scanner(System.in);
        
        // 1. Accept a number from the user
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        
        // Display the input number
        System.out.println("\n=== Analysis for Number: " + number + " ===");
        
        // 2. Determine and display whether the number is even or odd
        // Even numbers have remainder 0 when divided by 2
        // Odd numbers have remainder 1 when divided by 2
        if (number % 2 == 0) {
            System.out.println(number + " is EVEN");
        } else {
            System.out.println(number + " is ODD");
        }
        
        // 3. Determine and display whether the number is divisible by 5
        // A number is divisible by 5 if remainder is 0 when divided by 5
        if (number % 5 == 0) {
            System.out.println(number + " is divisible by 5");
        } else {
            System.out.println(number + " is NOT divisible by 5 (remainder: " + (number % 5) + ")");
        }
        
        // 4. Display the remainder when divided by 3
        int remainderBy3 = number % 3;
        System.out.println("Remainder when " + number + " is divided by 3: " + remainderBy3);
        
        // Bonus: Additional modulus demonstrations for learning
        System.out.println("\n=== Additional Modulus Information ===");
        System.out.println(number + " % 2 = " + (number % 2) + " (Even check)");
        System.out.println(number + " % 5 = " + (number % 5) + " (Divisible by 5 check)");
        System.out.println(number + " % 3 = " + (number % 3) + " (Remainder)");
        System.out.println(number + " % 10 = " + (number % 10) + " (Last digit)");
        
        // Close scanner
        scanner.close();
    }
}