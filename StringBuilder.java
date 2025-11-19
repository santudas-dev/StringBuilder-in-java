import java.util.*;
// Santu Das
/**
 * This program demonstrates the basic operations of StringBuilder in Java.
 * It is written in a clear, beginner-friendly way with detailed comments.
 */
class StringBuilderDemo {

    public static void main(String[] args) {

        // Scanner is used to take input from the user
        Scanner sc = new Scanner(System.in);

        // Creating an empty StringBuilder object
        StringBuilder sb = new StringBuilder();

        System.out.println("Enter a string input:");
        String input = sc.nextLine();

        System.out.println("\nOriginal Input: " + input);

        // Taking each character from input string and adding to StringBuilder
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i); // get each character
            sb.append(ch);             // store into StringBuilder
        }

        System.out.println("\nString stored in StringBuilder: " + sb);

        // Reverse the StringBuilder
        System.out.println("Reversed StringBuilder: " + sb.reverse());

        // Delete characters from index 1 to 2 (end index is exclusive)
        sb.delete(1, 3);
        System.out.println("After deleting characters from index 1 to 2: " + sb);

        // Delete a single character at index 0
        sb.deleteCharAt(0);
        System.out.println("After deleting character at index 0: " + sb);

        // Accessing a character using charAt()
        char firstChar = sb.charAt(0);
        System.out.println("Character at index 0: " + firstChar);

        // Changing a character at a specific index
        sb.setCharAt(0, 'X');
        System.out.println("After setting index 0 to 'X': " + sb);

        // Getting length and capacity of StringBuilder
        System.out.println("Length of StringBuilder: " + sb.length());
        System.out.println("Capacity of StringBuilder: " + sb.capacity());

        // Converting StringBuilder back to normal String
        String convertedString = sb.toString();
        System.out.println("Converted String: " + convertedString);

        sc.close(); // Always close Scanner
    }
}
