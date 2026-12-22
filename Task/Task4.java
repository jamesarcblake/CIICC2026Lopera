import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // 1. Use StringBuilder to reverse the input string
        String reversed = new StringBuilder(input).reverse().toString();

        // 2. Use equals() to compare the original and reversed strings
        if (input.equals(reversed)) {
            // 3. Print if they match
            System.out.println("The input string is a palindrome.");
        } else {
            // 4. Print if they do not match
            System.out.println("The input string is not a palindrome.");
        }

        scanner.close();
    }
}