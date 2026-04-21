import java.util.Scanner;

/**
 * Question 4(b): while Loop - Number Guessing Game
 * Generates random number (1-50) using Math.random()
 * User guesses until correct with hints "Too high" or "Too low"
 * Counts attempts and displays total at the end
 */
public class NumberGuessingGame {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Display game header
        displayWelcomeMessage();
        
        // 1. Generate random number between 1 and 50 using Math.random()
        // Math.random() returns double: 0.0 <= value < 1.0
        // Multiply by 50: 0.0 <= value < 50.0
        // Cast to int: 0 to 49
        // Add 1: 1 to 50
        int secretNumber = (int)(Math.random() * 50) + 1;
        
        // Variables to track game state
        int userGuess = 0;           // Store user's guess
        int attempts = 0;            // Count number of attempts
        boolean isCorrect = false;   // Flag to control the loop
        
        // Display game instructions
        System.out.println("\n🔢 I have generated a secret number between 1 and 50!");
        System.out.println("🎯 Try to guess it. I'll give you hints!");
        System.out.println("💡 Enter '0' at any time to quit the game.");
        System.out.println("==================================================");
        
        // 2. while loop - continues until user guesses correctly
        while (!isCorrect) {
            // Get user's guess with validation
            System.out.print("\nEnter your guess (1-50): ");
            
            // Check if input is an integer
            while (!scanner.hasNextInt()) {
                System.out.print("❌ Invalid input! Please enter a number: ");
                scanner.next(); // Clear invalid input
            }
            
            userGuess = scanner.nextInt();
            
            // Check for quit option
            if (userGuess == 0) {
                System.out.println("\n🚪 You chose to quit the game.");
                System.out.println("💔 The secret number was: " + secretNumber);
                System.out.println("👋 Better luck next time!");
                scanner.close();
                return;
            }
            
            // Validate guess range
            if (userGuess < 1 || userGuess > 50) {
                System.out.println("⚠️  Please enter a number between 1 and 50!");
                continue; // Skip the rest of the loop and ask again
            }
            
            // Increment attempt counter
            attempts++;
            
            // 3. Provide hints "Too high" or "Too low"
            if (userGuess > secretNumber) {
                System.out.println("📈 Too high! Try a lower number.");
            } else if (userGuess < secretNumber) {
                System.out.println("📉 Too low! Try a higher number.");
            } else {
                // 4. User guessed correctly - ends the loop
                isCorrect = true;
                System.out.println("\n🎉🎉🎉 CONGRATULATIONS! 🎉🎉🎉");
                System.out.println("✅ You guessed the correct number: " + secretNumber);
                System.out.println("📊 Total attempts: " + attempts);
                
                // Provide feedback based on performance
                provideFeedback(attempts);
            }
        }
        
        // Display game summary
        displayGameSummary(secretNumber, attempts);
        
        scanner.close();
    }
    
    // Method to display welcome message
    public static void displayWelcomeMessage() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║        NUMBER GUESSING GAME               ║");
        System.out.println("║        Guess the secret number (1-50)     ║");
        System.out.println("╚════════════════════════════════════════════╝");
    }
    
    // Method to provide feedback based on performance
    public static void provideFeedback(int attempts) {
        System.out.println("\n📝 Performance Feedback:");
        if (attempts == 1) {
            System.out.println("🏆 PERFECT! You're a mind reader! 🏆");
        } else if (attempts <= 3) {
            System.out.println("🌟 Excellent! Great guessing skills! 🌟");
        } else if (attempts <= 5) {
            System.out.println("👍 Good job! You got it within 5 attempts! 👍");
        } else if (attempts <= 8) {
            System.out.println("🙂 Nice work! Keep practicing to improve! 🙂");
        } else {
            System.out.println("💪 Good effort! Try using binary search strategy next time! 💪");
        }
    }
    
    // Method to display game summary
    public static void displayGameSummary(int secretNumber, int attempts) {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║              GAME SUMMARY                  ║");
        System.out.println("╠════════════════════════════════════════════╣");
        System.out.printf("║  Secret Number: %-28d║\n", secretNumber);
        System.out.printf("║  Total Attempts: %-26d║\n", attempts);
        System.out.println("╚════════════════════════════════════════════╝");
    }
}