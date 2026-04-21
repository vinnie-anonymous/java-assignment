/**
 * Question 4(a): for Loop - Sum of Even Numbers
 * Calculates sum, count, and average of even numbers between 1 and 100
 * Uses for loop with conditional checking
 */
public class SumOfEvenNumbers {
    public static void main(String[] args) {
        
        // Display header
        System.out.println("==========================================");
        System.out.println("     SUM OF EVEN NUMBERS (1 to 100)");
        System.out.println("==========================================");
        
        // Variable declarations
        int sum = 0;           // To store sum of even numbers
        int count = 0;         // To store count of even numbers
        double average = 0;    // To store average of even numbers
        
        // Method 1: Using for loop with if condition
        System.out.println("\n--- Method 1: Checking each number ---");
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {  // Check if number is even
                sum = sum + i;  // Add to sum
                count++;         // Increment count
                System.out.print(i + " ");  // Display even numbers
                if (count % 10 == 0) {
                    System.out.println();  // New line after every 10 numbers
                }
            }
        }
        
        // Calculate average
        if (count > 0) {
            average = (double) sum / count;
        }
        
        // Display results
        System.out.println("\n\n=== RESULTS ===");
        System.out.println("Sum of even numbers (1 to 100): " + sum);
        System.out.println("Count of even numbers: " + count);
        System.out.printf("Average of even numbers: %.2f\n", average);
        
        // Verification using formula
        verifyResults(sum, count, average);
    }
    
    // Method to verify results using mathematical formula
    public static void verifyResults(int sum, int count, double average) {
        System.out.println("\n--- Verification ---");
        System.out.println("Even numbers from 1 to 100: 2, 4, 6, ..., 100");
        System.out.println("This is an arithmetic sequence with:");
        System.out.println("  First term (a) = 2");
        System.out.println("  Last term (l) = 100");
        System.out.println("  Common difference (d) = 2");
        
        // Formula verification
        int expectedCount = 100 / 2;  // 50 even numbers
        int expectedSum = (2 + 100) * 50 / 2;  // Formula: n(a+l)/2 = 50*(2+100)/2 = 2550
        double expectedAverage = (double) expectedSum / expectedCount;
        
        System.out.println("Expected count: " + expectedCount);
        System.out.println("Expected sum: " + expectedSum);
        System.out.println("Expected average: " + expectedAverage);
        
        if (sum == expectedSum && count == expectedCount && average == expectedAverage) {
            System.out.println("✓ Results verified correctly!");
        }
    }
}