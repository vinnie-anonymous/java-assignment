import java.util.Scanner;

/**
 * Question 3(a): if-else if Ladder - Grade Calculator
 * Determines grade and remark based on JKUAT grading system
 * Handles invalid marks (below 0 or above 100)
 */
public class GradeCalculator {
    public static void main(String[] args) {
        // Create Scanner object for console input
        Scanner scanner = new Scanner(System.in);
        
        // Display header
        System.out.println("==========================================");
        System.out.println("     JKUAT GRADE CALCULATOR");
        System.out.println("==========================================");
        
        // 1. Accept student's marks (0-100)
        System.out.print("Enter student's marks (0-100): ");
        int marks = scanner.nextInt();
        
        System.out.println("\n--- Result ---");
        
        // 2. Handle invalid marks (below 0 or above 100)
        if (marks < 0 || marks > 100) {
            System.out.println("INVALID MARKS!");
            System.out.println("Marks should be between 0 and 100.");
            System.out.println("Please run the program again with valid marks.");
        } 
        // 3. Use if-else if ladder to determine grade based on JKUAT system
        else if (marks >= 70 && marks <= 100) {
            System.out.println("Grade: A");
            System.out.println("Remark: Excellent");
            System.out.println("🎉 Congratulations! Outstanding performance!");
        }
        else if (marks >= 60 && marks <= 69) {
            System.out.println("Grade: B");
            System.out.println("Remark: Very Good");
            System.out.println("👍 Well done! Great achievement!");
        }
        else if (marks >= 50 && marks <= 59) {
            System.out.println("Grade: C");
            System.out.println("Remark: Good");
            System.out.println("📚 Good work! Keep improving!");
        }
        else if (marks >= 40 && marks <= 49) {
            System.out.println("Grade: D");
            System.out.println("Remark: Pass");
            System.out.println("✅ You passed! More effort needed for higher grades.");
        }
        else if (marks >= 0 && marks <= 39) {
            System.out.println("Grade: E");
            System.out.println("Remark: Fail");
            System.out.println("❌ Unfortunately, you did not pass.");
            System.out.println("   Please work harder and seek help.");
        }
        
        // Display additional information for valid marks
        if (marks >= 0 && marks <= 100) {
            System.out.println("\n--- Summary ---");
            System.out.println("Marks Scored: " + marks);
            System.out.println("Grade Point: " + calculateGradePoint(marks));
        }
        
        scanner.close();
    }
    
    // Helper method to calculate grade point (bonus)
    public static String calculateGradePoint(int marks) {
        if (marks >= 70) return "4.0";
        else if (marks >= 60) return "3.5";
        else if (marks >= 50) return "3.0";
        else if (marks >= 40) return "2.0";
        else return "0.0";
    }
}