import java.util.Scanner;

/**
 * Question 3(c): Switch Statement - Day of Week
 * Accepts a number (1-7) and displays the corresponding day
 * Uses switch statement with default case for invalid input
 */
public class DayOfWeek {
    public static void main(String[] args) {
        // Create Scanner object for console input
        Scanner scanner = new Scanner(System.in);
        
        // Display header
        System.out.println("==========================================");
        System.out.println("     DAY OF WEEK CALENDAR");
        System.out.println("==========================================");
        System.out.println("1 - Monday");
        System.out.println("2 - Tuesday");
        System.out.println("3 - Wednesday");
        System.out.println("4 - Thursday");
        System.out.println("5 - Friday");
        System.out.println("6 - Saturday");
        System.out.println("7 - Sunday");
        System.out.println("==========================================");
        
        // 1. Accept a number from 1 to 7
        System.out.print("Enter a number (1-7): ");
        int dayNumber = scanner.nextInt();
        
        System.out.println("\n--- Result ---");
        
        // 2. Use switch statement to display corresponding day
        // 3. Include default case for invalid input
        switch (dayNumber) {
            case 1:
                System.out.println("Day: Monday");
                System.out.println("📅 First day of work week!");
                break;
                
            case 2:
                System.out.println("Day: Tuesday");
                System.out.println("📅 Second day of work week!");
                break;
                
            case 3:
                System.out.println("Day: Wednesday");
                System.out.println("📅 Mid-week day!");
                break;
                
            case 4:
                System.out.println("Day: Thursday");
                System.out.println("📅 Almost Friday!");
                break;
                
            case 5:
                System.out.println("Day: Friday");
                System.out.println("🎉 Last work day! Weekend is coming!");
                break;
                
            case 6:
                System.out.println("Day: Saturday");
                System.out.println("🎊 Weekend! Time to relax!");
                break;
                
            case 7:
                System.out.println("Day: Sunday");
                System.out.println("🙏 Rest day! Prepare for Monday!");
                break;
                
            default:
                System.out.println("Invalid input!");
                System.out.println("Please enter a number between 1 and 7.");
                System.out.println("You entered: " + dayNumber);
                break;
        }
        
        scanner.close();
    }
}