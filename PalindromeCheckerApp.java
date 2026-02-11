import java.util.Scanner;

/**
 * =========================================================
 * MAIN CLASS - PalindromeCheckerApp
 * =========================================================
 *
 * Description:
 * This application checks whether a given word or sentence
 * is a palindrome.
 *
 * Features:
 * - Displays welcome message
 * - Accepts user input
 * - Ignores spaces, punctuation, and case
 * - Checks palindrome
 * - Allows multiple checks
 *
 * @author Developer
 * @version 1.0
 */

public class PalindromeCheckerApp {

    /**
     * Application entry point.
     *
     * @param args Command-line arguments
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===========================================");
        System.out.println("        WELCOME TO PALINDROME CHECKER      ");
        System.out.println("===========================================");
        System.out.println("Version: 1.0");
        System.out.println();

        boolean continueChecking = true;

        while (continueChecking) {

            System.out.print("Enter a word or sentence: ");
            String input = scanner.nextLine();

            if (isPalindrome(input)) {
                System.out.println("Result: ✅ It is a PALINDROME.");
            } else {
                System.out.println("Result: ❌ It is NOT a palindrome.");
            }

            System.out.println();
            System.out.print("Do you want to check another? (yes/no): ");
            String choice = scanner.nextLine();

            if (!choice.equalsIgnoreCase("yes")) {
                continueChecking = false;
            }

            System.out.println();
        }

        System.out.println("===========================================");
        System.out.println("Thank you for using Palindrome Checker!");
        System.out.println("Application closed.");
        System.out.println("===========================================");

        scanner.close();
    }

    /**
     * Checks whether the given text is a palindrome.
     *
     * Rules:
     * - Ignores case
     * - Removes non-alphanumeric characters
     *
     * @param text Input string
     * @return true if palindrome, otherwise false
     */
    public static boolean isPalindrome(String text) {

        // Remove non-alphanumeric characters and convert to lowercase
        String cleaned = text.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        // Reverse the cleaned string
        String reversed = new StringBuilder(cleaned).reverse().toString();

        return cleaned.equals(reversed);
    }
}

