import javax.swing.JOptionPane;

/**
 * Question 1(c): Input Conversion using Wrapper Classes
 * Demonstrates converting String input to integers using Integer.parseInt()
 * Performs arithmetic operations and displays results
 */
public class WrapperClassConversion {
    public static void main(String[] args) {
        
        // 1. Accept first number as String using JOptionPane
        String firstNumberStr = JOptionPane.showInputDialog(
            null,
            "Enter the first number:",
            "First Number Input",
            JOptionPane.QUESTION_MESSAGE
        );
        
        // 2. Accept second number as String using JOptionPane
        String secondNumberStr = JOptionPane.showInputDialog(
            null,
            "Enter the second number:",
            "Second Number Input",
            JOptionPane.QUESTION_MESSAGE
        );
        
        // Check if user cancelled either input
        if (firstNumberStr == null || secondNumberStr == null) {
            JOptionPane.showMessageDialog(
                null,
                "Operation cancelled. Please run the program again.",
                "Cancelled",
                JOptionPane.WARNING_MESSAGE
            );
            System.out.println("User cancelled the operation.");
            return;  // Exit the program
        }
        
        // 3. Convert Strings to integers using Integer.parseInt()
        int num1 = Integer.parseInt(firstNumberStr);
        int num2 = Integer.parseInt(secondNumberStr);
        
        // 4. Calculate arithmetic operations
        int sum = num1 + num2;
        int difference = num1 - num2;
        int product = num1 * num2;
        
        // Handle division by zero
        String quotientResult;
        if (num2 != 0) {
            double quotient = (double) num1 / num2;
            quotientResult = String.format("%.2f", quotient);
        } else {
            quotientResult = "Undefined (division by zero)";
        }
        
        // 5. Build the output message
        String outputMessage = String.format(
            "=== Arithmetic Results ===\n\n" +
            "First Number: %d\n" +
            "Second Number: %d\n\n" +
            "Sum (%d + %d) = %d\n" +
            "Difference (%d - %d) = %d\n" +
            "Product (%d × %d) = %d\n" +
            "Quotient (%d ÷ %d) = %s",
            num1, num2,
            num1, num2, sum,
            num1, num2, difference,
            num1, num2, product,
            num1, num2, quotientResult
        );
        
        // 6. Display results using showMessageDialog()
        JOptionPane.showMessageDialog(
            null,
            outputMessage,
            "Calculation Results",
            JOptionPane.INFORMATION_MESSAGE
        );
        
        // Console output for autograder reference
        System.out.println("First number: " + num1);
        System.out.println("Second number: " + num2);
        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);
        System.out.println("Product: " + product);
        System.out.println("Quotient: " + quotientResult);
    }
}