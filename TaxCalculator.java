import java.util.Scanner;

/**
 * Question 3(b): Nested if-else - Tax Calculator
 * Calculates tax based on employee's gender and monthly salary
 * Displays gender, salary, tax amount, and net salary
 */
public class TaxCalculator {
    public static void main(String[] args) {
        // Create Scanner object for console input
        Scanner scanner = new Scanner(System.in);
        
        // Display header
        System.out.println("==========================================");
        System.out.println("     EMPLOYEE TAX CALCULATOR");
        System.out.println("==========================================");
        
        // 1. Accept employee's gender (M/F)
        System.out.print("Enter employee's gender (M/F): ");
        String gender = scanner.next().toUpperCase();
        
        // Validate gender input
        if (!gender.equals("M") && !gender.equals("F")) {
            System.out.println("Invalid gender! Please enter M or F.");
            System.out.println("Program terminated.");
            scanner.close();
            return;
        }
        
        // 2. Accept monthly salary
        System.out.print("Enter monthly salary: ");
        double salary = scanner.nextDouble();
        
        // Validate salary (should be positive)
        if (salary < 0) {
            System.out.println("Invalid salary! Salary cannot be negative.");
            System.out.println("Program terminated.");
            scanner.close();
            return;
        }
        
        System.out.println("\n--- Tax Calculation Result ---");
        
        // Variables to store tax rate and tax amount
        double taxRate = 0;
        double taxAmount = 0;
        
        // 3. Calculate tax using nested if-else based on gender and salary range
        // Outer if-else for gender
        if (gender.equals("M")) {
            // Male employee - inner if-else for salary range
            if (salary < 30000) {
                taxRate = 0.10;  // 10% tax rate
                taxAmount = salary * taxRate;
            } else {
                taxRate = 0.15;  // 15% tax rate
                taxAmount = salary * taxRate;
            }
        } else {  // gender equals "F"
            // Female employee - inner if-else for salary range
            if (salary < 25000) {
                taxRate = 0.08;  // 8% tax rate
                taxAmount = salary * taxRate;
            } else {
                taxRate = 0.12;  // 12% tax rate
                taxAmount = salary * taxRate;
            }
        }
        
        // 4. Calculate net salary (salary - tax)
        double netSalary = salary - taxAmount;
        
        // Display results with proper formatting
        displayResults(gender, salary, taxRate, taxAmount, netSalary);
        
        scanner.close();
    }
    
    // Method to display formatted results
    public static void displayResults(String gender, double salary, 
                                      double taxRate, double taxAmount, 
                                      double netSalary) {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│           TAX CALCULATION SUMMARY        │");
        System.out.println("├─────────────────────────────────────────┤");
        System.out.printf("│ Gender              : %-23s│\n", 
                          gender.equals("M") ? "Male" : "Female");
        System.out.printf("│ Monthly Salary      : %-23.2f│\n", salary);
        System.out.printf("│ Tax Rate            : %-23.0f%%│\n", taxRate * 100);
        System.out.printf("│ Tax Amount          : %-23.2f│\n", taxAmount);
        System.out.printf("│ Net Salary          : %-23.2f│\n", netSalary);
        System.out.println("└─────────────────────────────────────────┘");
        
        // Additional information
        System.out.println("\n--- Detailed Breakdown ---");
        System.out.println("Gross Salary:  " + String.format("%.2f", salary));
        System.out.println("Tax Deducted:  " + String.format("%.2f", taxAmount));
        System.out.println("Net Pay:       " + String.format("%.2f", netSalary));
        
        if (gender.equals("M")) {
            System.out.println("\nNote: Male employees pay " + (int)(taxRate*100) + 
                             "% tax based on salary bracket (threshold: 30,000)");
        } else {
            System.out.println("\nNote: Female employees pay " + (int)(taxRate*100) + 
                             "% tax based on salary bracket (threshold: 25,000)");
        }
    }
}