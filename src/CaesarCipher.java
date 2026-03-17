import java.util.Scanner;

public class CaesarCipher {

    // Core Caesar cipher method
    public static String caesar(String text, int shift) {
        StringBuilder result = new StringBuilder();

        // Normalize shift to 0–25
        shift = shift % 26;
        if (shift < 0) {
            shift += 26;
        }

        for (char ch : text.toCharArray()) {
            if (ch >= 'A' && ch <= 'Z') {
                // Uppercase
                int originalPos = ch - 'A';
                int newPos = (originalPos + shift) % 26;
                char newChar = (char) ('A' + newPos);
                result.append(newChar);
            } else if (ch >= 'a' && ch <= 'z') {
                // Lowercase
                int originalPos = ch - 'a';
                int newPos = (originalPos + shift) % 26;
                char newChar = (char) ('a' + newPos);
                result.append(newChar);
            } else {
                // Non-letter: keep as is
                result.append(ch);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Caesar Cipher in Java");
        System.out.print("Enter your text: ");
        String text = scanner.nextLine();

        System.out.print("Enter shift (e.g., 3): ");
        int shift = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Encrypt or Decrypt? (E/D): ");
        char choice = scanner.nextLine().trim().toUpperCase().charAt(0);

        String output;
        if (choice == 'E') {
            output = caesar(text, shift);      // encrypt: shift forward
        } else if (choice == 'D') {
            output = caesar(text, -shift);     // decrypt: shift backward
        } else {
            System.out.println("Invalid choice.");
            scanner.close();
            return;
        }

        System.out.println("Result: " + output);
        scanner.close();
    }
}