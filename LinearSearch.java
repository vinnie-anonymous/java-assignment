import java.util.Scanner;

/**
 * Question 5(b): Array Search - Linear Search
 * Creates array of 10 integers, performs linear search for user input key
 * Displays index position if found, or "Element not found"
 * Shows total number of comparisons made
 */
public class LinearSearch {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // 1. Create an array of 10 integers
        int[] numbers = {23, 45, 12, 67, 34, 89, 56, 78, 90, 33};
        
        // Display header
        displayHeader();
        
        // Display the array contents
        displayArray(numbers);
        
        // 2. Accept search key from user
        System.out.print("\n🔍 Enter the number to search: ");
        while (!scanner.hasNextInt()) {
            System.out.print("❌ Invalid input! Please enter an integer: ");
            scanner.next();
        }
        int searchKey = scanner.nextInt();
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    LINEAR SEARCH RESULT");
        System.out.println("=".repeat(60));
        
        // 3. Perform linear search
        performLinearSearch(numbers, searchKey);
        
        scanner.close();
    }
    
    // Method to display header
    public static void displayHeader() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║              LINEAR SEARCH ALGORITHM               ║");
        System.out.println("║         Search for an element in an array          ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
    }
    
    // Method to display array contents
    public static void displayArray(int[] arr) {
        System.out.println("\n📋 Array Contents:");
        System.out.println("   ┌─────────────────────────────────────────────────┐");
        System.out.print("   │ Index:  ");
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("%3d ", i);
        }
        System.out.println(" │");
        System.out.print("   │ Value:  ");
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("%3d ", arr[i]);
        }
        System.out.println(" │");
        System.out.println("   └─────────────────────────────────────────────────┘");
    }
    
    // Method to perform linear search and display results
    public static void performLinearSearch(int[] arr, int searchKey) {
        int comparisons = 0;
        int foundIndex = -1;
        
        System.out.println("\n🔎 Searching for: " + searchKey);
        System.out.println("\n   Step-by-step search process:");
        System.out.println("   ┌───────┬─────────┬────────────┬──────────┐");
        System.out.println("   │ Step  │ Index   │  Value     │ Compare  │");
        System.out.println("   ├───────┼─────────┼────────────┼──────────┤");
        
        // Linear search algorithm
        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            System.out.printf("   │  %2d   │   %2d    │    %3d     │  %d == %d?  │\n", 
                              (i + 1), i, arr[i], arr[i], searchKey);
            
            if (arr[i] == searchKey) {
                foundIndex = i;
                System.out.println("   ├───────┴─────────┴────────────┴──────────┤");
                System.out.println("   │         ✓ MATCH FOUND! ✓                 │");
                break;
            }
        }
        
        if (foundIndex == -1) {
            System.out.println("   ├───────┴─────────┴────────────┴──────────┤");
            System.out.println("   │         ✗ NO MATCH FOUND ✗                │");
        }
        System.out.println("   └──────────────────────────────────────────┘");
        
        // Display results
        System.out.println("\n📊 SEARCH RESULTS:");
        System.out.println("   • Search key: " + searchKey);
        System.out.println("   • Total comparisons made: " + comparisons);
        
        if (foundIndex != -1) {
            System.out.println("   • Status: ✓ ELEMENT FOUND");
            System.out.println("   • First occurrence at index: " + foundIndex);
            System.out.println("   • Position (1-based): " + (foundIndex + 1));
        } else {
            System.out.println("   • Status: ✗ ELEMENT NOT FOUND");
            System.out.println("   • Message: Element " + searchKey + " not found in the array");
        }
        
        // Performance analysis
        displayPerformanceAnalysis(comparisons, arr.length, foundIndex != -1);
    }
    
    // Method to display performance analysis
    public static void displayPerformanceAnalysis(int comparisons, int arraySize, boolean found) {
        System.out.println("\n📈 PERFORMANCE ANALYSIS:");
        System.out.println("   • Array size: " + arraySize + " elements");
        System.out.println("   • Comparisons made: " + comparisons);
        
        if (found) {
            System.out.println("   • Best case: 1 comparison (if first element)");
            System.out.println("   • Worst case: " + arraySize + " comparisons (if last element)");
            System.out.println("   • Average case: ~" + (arraySize / 2) + " comparisons");
            System.out.printf("   • Efficiency for this search: %.1f%%\n", 
                              (double)(arraySize - comparisons + 1) / arraySize * 100);
        } else {
            System.out.println("   • Best case: 1 comparison (if first element)");
            System.out.println("   • Worst case: " + arraySize + " comparisons (if not found)");
            System.out.println("   • This search examined all " + arraySize + " elements");
            System.out.println("   • Time complexity: O(n) - Linear time");
        }
    }
}