import javax.swing.JOptionPane;

/**
 * Question 1(b): Dialog Box Input and Output using JOptionPane
 * Demonstrates graphical dialog boxes for input/output
 */
public class DialogInputOutput {
    public static void main(String[] args) {
        // 1. Ask for favorite food using showInputDialog()
        String favoriteFood = JOptionPane.showInputDialog(
            null,                          // Parent component (null = center screen)
            "Enter your favorite food:",   // Prompt message
            "Favorite Food",               // Dialog title
            JOptionPane.QUESTION_MESSAGE   // Message type (question icon)
        );
        
        // 2. Ask for favorite color using showInputDialog()
        String favoriteColor = JOptionPane.showInputDialog(
            null,
            "Enter your favorite color:",
            "Favorite Color",
            JOptionPane.QUESTION_MESSAGE
        );
        
        // 3. Create the output message
        String outputMessage = "Your favorite food is " + favoriteFood + 
                               " and favorite color is " + favoriteColor;
        
        // 4. Display the message using showMessageDialog()
        JOptionPane.showMessageDialog(
            null,                          // Parent component
            outputMessage,                 // Message to display
            "Your Preferences",            // Dialog title
            JOptionPane.INFORMATION_MESSAGE // Message type (info icon)
        );
        
        // Optional: Also display in console for debugging/autograder reference
        System.out.println(outputMessage);
    }
}