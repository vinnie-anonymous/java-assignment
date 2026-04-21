import java.util.Scanner;

/**
 * Question 5(a): One-Dimensional Array - Student Marks
 * Creates array for 8 students, accepts marks, calculates statistics
 * Displays highest, lowest, sum, average, pass/fail count, and reverse order
 */
public class StudentMarks {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Constants
        final int NUM_STUDENTS = 8;
        
        // Display header
        displayHeader();
        
        // 1. Create an array to store marks for 8 students
        double[] marks = new double[NUM_STUDENTS];
        
        // 2. Accept marks from the user using a for loop
        System.out.println("\n📝 Enter marks for " + NUM_STUDENTS + " students:");
        System.out.println("   (Marks should be between 0 and 100)");
        System.out.println("   " + "-".repeat(40));
        
        for (int i = 0; i < NUM_STUDENTS; i++) {
            System.out.print("   Student " + (i + 1) + " marks: ");
            
            // Input validation
            while (!scanner.hasNextDouble()) {
                System.out.print("   ❌ Invalid! Enter a number (0-100): ");
                scanner.next();
            }
            
            double mark = scanner.nextDouble();
            
            // Validate mark range
            if (mark < 0 || mark > 100) {
                System.out.println("   ⚠️  Marks should be between 0 and 100. Setting to 0.");
                marks[i] = 0;
            } else {
                marks[i] = mark;
            }
        }
        
        // 3. Calculate statistics
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    STUDENT MARKS REPORT");
        System.out.println("=".repeat(60));
        
        // Display all entered marks
        displayAllMarks(marks);
        
        // Calculate and display highest mark
        double highest = findHighest(marks);
        System.out.printf("\n📊 Highest mark: %.2f", highest);
        
        // Calculate and display lowest mark
        double lowest = findLowest(marks);
        System.out.printf("\n📊 Lowest mark: %.2f", lowest);
        
        // Calculate and display sum
        double sum = calculateSum(marks);
        System.out.printf("\n📊 Sum of all marks: %.2f", sum);
        
        // Calculate and display average
        double average = calculateAverage(marks, sum);
        System.out.printf("\n📊 Average marks: %.2f", average);
        
        // Calculate and display pass/fail counts
        int passCount = countPassing(marks);
        int failCount = NUM_STUDENTS - passCount;
        System.out.println("\n📊 Number of students who passed (≥50): " + passCount);
        System.out.println("📊 Number of students who failed (<50): " + failCount);
        
        // Display pass percentage
        double passPercentage = (double) passCount / NUM_STUDENTS * 100;
        System.out.printf("📊 Pass percentage: %.1f%%\n", passPercentage);
        
        // 4. Display all marks in reverse order
        displayReverseOrder(marks);
        
        // Display additional statistics
        displayGradeDistribution(marks);
        
        scanner.close();
    }
    
    // Method to display header
    public static void displayHeader() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║           STUDENT MARKS ANALYSIS SYSTEM           ║");
        System.out.println("║                 8 Students Record                 ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
    }
    
    // Method to display all entered marks
    public static void displayAllMarks(double[] marks) {
        System.out.println("\n📋 Entered Marks:");
        System.out.println("   ┌──────────┬─────────┐");
        System.out.println("   │ Student  │  Marks  │");
        System.out.println("   ├──────────┼─────────┤");
        for (int i = 0; i < marks.length; i++) {
            System.out.printf("   │ Student %2d │ %7.2f │\n", (i + 1), marks[i]);
        }
        System.out.println("   └──────────┴─────────┘");
    }
    
    // Method to find highest mark
    public static double findHighest(double[] marks) {
        double highest = marks[0];
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] > highest) {
                highest = marks[i];
            }
        }
        return highest;
    }
    
    // Method to find lowest mark
    public static double findLowest(double[] marks) {
        double lowest = marks[0];
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] < lowest) {
                lowest = marks[i];
            }
        }
        return lowest;
    }
    
    // Method to calculate sum of all marks
    public static double calculateSum(double[] marks) {
        double sum = 0;
        for (int i = 0; i < marks.length; i++) {
            sum += marks[i];
        }
        return sum;
    }
    
    // Method to calculate average
    public static double calculateAverage(double[] marks, double sum) {
        return sum / marks.length;
    }
    
    // Method to count number of students who passed (marks >= 50)
    public static int countPassing(double[] marks) {
        int count = 0;
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] >= 50) {
                count++;
            }
        }
        return count;
    }
    
    // Method to display marks in reverse order
    public static void displayReverseOrder(double[] marks) {
        System.out.println("\n🔄 Marks in Reverse Order:");
        System.out.println("   ┌──────────┬─────────┐");
        System.out.println("   │ Position │  Marks  │");
        System.out.println("   ├──────────┼─────────┤");
        for (int i = marks.length - 1; i >= 0; i--) {
            System.out.printf("   │    %2d    │ %7.2f │\n", (marks.length - i), marks[i]);
        }
        System.out.println("   └──────────┴─────────┘");
    }
    
    // Method to display grade distribution
    public static void displayGradeDistribution(double[] marks) {
        System.out.println("\n📊 Grade Distribution:");
        System.out.println("   ┌─────────────┬──────────┬────────┐");
        System.out.println("   │ Grade Range │  Count   │   %    │");
        System.out.println("   ├─────────────┼──────────┼────────┤");
        
        int aCount = 0, bCount = 0, cCount = 0, dCount = 0, fCount = 0;
        
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] >= 70) aCount++;
            else if (marks[i] >= 60) bCount++;
            else if (marks[i] >= 50) cCount++;
            else if (marks[i] >= 40) dCount++;
            else fCount++;
        }
        
        System.out.printf("   │ 70-100 (A)  │ %8d │ %6.1f%% │\n", aCount, (double)aCount/8*100);
        System.out.printf("   │ 60-69 (B)   │ %8d │ %6.1f%% │\n", bCount, (double)bCount/8*100);
        System.out.printf("   │ 50-59 (C)   │ %8d │ %6.1f%% │\n", cCount, (double)cCount/8*100);
        System.out.printf("   │ 40-49 (D)   │ %8d │ %6.1f%% │\n", dCount, (double)dCount/8*100);
        System.out.printf("   │ 0-39 (F)    │ %8d │ %6.1f%% │\n", fCount, (double)fCount/8*100);
        System.out.println("   └─────────────┴──────────┴────────┘");
    }
}