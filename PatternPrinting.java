/**
 * Question 4(d): Nested Loop - Pattern Printing
 * Prints two patterns using nested for loops
 * Pattern 1: Right triangle (increasing stars)
 * Pattern 2: Right triangle (decreasing stars)
 */
public class PatternPrinting {
    public static void main(String[] args) {
        
        // Display header
        System.out.println("==========================================");
        System.out.println("     PATTERN PRINTING USING NESTED LOOPS");
        System.out.println("==========================================");
        
        // Print both patterns side by side
        System.out.println("\nPattern 1:\t\t\tPattern 2:");
        System.out.println("=========\t\t\t=========");
        
        // Nested loop to print both patterns simultaneously
        for (int i = 1; i <= 5; i++) {
            // Pattern 1: Increasing stars (left-aligned)
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            
            // Space between patterns
            System.out.print("\t\t\t");
            
            // Pattern 2: Decreasing stars (left-aligned)
            for (int j = i; j <= 5; j++) {
                System.out.print("*");
            }
            
            // Move to next line
            System.out.println();
        }
        
        System.out.println("\n==========================================");
        System.out.println("     PATTERN DETAILS");
        System.out.println("==========================================");
        System.out.println("Pattern 1: Increasing triangle (1 to 5 stars)");
        System.out.println("Pattern 2: Decreasing triangle (5 to 1 stars)");
        System.out.println("Both patterns use nested for loops.");
    }
}