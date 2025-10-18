import java.util.Scanner;

public class Cipher {

    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();
        shift = ((shift % 26) + 26) % 26;

        for (char character : text.toCharArray()) {
            if (Character.isLetter(character)) {
                char base = Character.isLowerCase(character) ? 'a' : 'A';
                char shifted = (char) ((character - base + shift) % 26 + base);
                result.append(shifted);
            } else {
                result.append(character);
            }
        }
        return result.toString();
    }

    public static String decrypt(String text, int shift) {
        shift = ((shift % 26) + 26) % 26;
        return encrypt(text, 26 - shift);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter text: ");
        String inputText = scanner.nextLine();

        System.out.print("Enter shift key (0-25): ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number between 0 and 25.");
            scanner.close();
            return;
        }
        int shiftKey = scanner.nextInt();

        System.out.print("Encrypt or Decrypt (E/D): ");
        String choice = scanner.next().trim().toUpperCase();

        String result;
        if (choice.equals("E")) {
            result = encrypt(inputText, shiftKey);
            System.out.println("Encrypted text: " + result);
        } else if (choice.equals("D")) {
            result = decrypt(inputText, shiftKey);
            System.out.println("Decrypted text: " + result);
        } else {
            System.out.println("Invalid choice. Please enter 'E' or 'D'.");
        }

        scanner.close();
    }
}
