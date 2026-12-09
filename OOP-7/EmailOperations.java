//Develop a Java program to accept a student's email address and perform the following string operations: Determine and display the length of the email address.Extract and display the username (the part of the email address before the @ symbol). Extract and display the domain name (the part of the email address after the @ symbol) and compare it with the valid domain "bmsce.ac.in" to verify whether the email belongs to the institution. Convert the complete email address to lowercase and display the modified string.Check whether the email address starts with a given prefix (such as a student registration number) and display an appropriate message. Check whether the email address ends with the valid domain "bmsce.ac.in" and display the result. Replace the domain "bmsce.ac.in" with "cse.bmsce.ac.in" and display the updated email address. Check whether the email address contains a specific character or sequence (such as "cse" or "2025") and display the result. Remove any leading or trailing spaces in the entered email address and display the trimmed email using an appropriate string method. Compare two email addresses entered by the user and display whether they are identical, ignoring case differences.
import java.util.Scanner;

public class EmailOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String validDomain = "bmsce.ac.in";

        System.out.println("--- Email Operations Program ---");

        // 1. Accept student email address
        System.out.print("Enter your email address: ");
        String email = sc.nextLine();

        // Remove leading/trailing spaces (operation 8)
        String trimmedEmail = email.trim();
        System.out.println("Trimmed email: " + trimmedEmail);

        // Operations on trimmed email
        // 1. Length
        System.out.println("Length of email: " + trimmedEmail.length());

        // Find '@' position
        int atIndex = trimmedEmail.indexOf('@');

        if (atIndex == -1) {
            System.out.println("Invalid email: '@' symbol not found.");
            sc.close();
            return;
        }

        // 2. Extract username
        String username = trimmedEmail.substring(0, atIndex);
        System.out.println("Username: " + username);

        // 3. Extract domain
        String domain = trimmedEmail.substring(atIndex + 1);
        System.out.println("Domain name: " + domain);

        // Compare domain with valid domain
        if (domain.equals(validDomain)) {
            System.out.println("This email belongs to the institution.");
        } else {
            System.out.println("This email does NOT belong to the institution.");
        }

        // 4. Convert to lowercase
        String lowerEmail = trimmedEmail.toLowerCase();
        System.out.println("Lowercase email: " + lowerEmail);

        // 5. Check prefix
        String prefix = username; // Using username as prefix
        if (trimmedEmail.startsWith(prefix)) {
            System.out.println("Email starts with prefix: " + prefix);
        } else {
            System.out.println("Email does not start with prefix: " + prefix);
        }

        // 6. Check if email ends with valid domain
        if (trimmedEmail.endsWith(validDomain)) {
            System.out.println("Email ends with valid domain: " + validDomain);
        } else {
            System.out.println("Email does not end with valid domain: " + validDomain);
        }

        // 7. Replace domain
        String updatedEmail = trimmedEmail.replaceFirst(validDomain, "cse." + validDomain);
        System.out.println("Updated email: " + updatedEmail);

        // 9. Check for specific character or sequence
        String searchSeq = "cse";
        if (trimmedEmail.contains(searchSeq)) {
            System.out.println("Email contains sequence: " + searchSeq);
        } else {
            System.out.println("Email does not contain sequence: " + searchSeq);
        }

        // 10. Compare two email addresses (case-insensitive)
        System.out.print("Enter another email to compare: ");
        String email2 = sc.nextLine();
        String trimmedEmail2 = email2.trim();

        if (trimmedEmail.equalsIgnoreCase(trimmedEmail2)) {
            System.out.println("The two email addresses are identical (ignoring case).");
        } else {
            System.out.println("The two email addresses are different.");
        }

        sc.close();
    }
}