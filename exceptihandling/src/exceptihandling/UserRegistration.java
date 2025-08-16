package exceptihandling;
import java.util.Scanner;

class InvalidUserDataException extends Exception {
    public InvalidUserDataException(String message) {
        super(message);
    }
}

public class UserRegistration {
    public static void main(String[] args) {
        String expectedUsername = "ram";
        String expectedEmail = "ram@example.com";
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter username: ");
            String inputUsername = sc.nextLine();

            System.out.print("Enter email: ");
            String inputEmail = sc.nextLine();

            
            if (inputUsername == null || inputUsername.trim().isEmpty()) {
                throw new InvalidUserDataException("Username cannot be empty.");
            } else if (inputEmail == null || !inputEmail.contains("@") || !inputEmail.contains(".")) {
                throw new InvalidUserDataException("Email format is invalid.");
            }
            
            if (expectedUsername.equals(inputUsername) && expectedEmail.equals(inputEmail)) {
                System.out.println("Registered successfully.");
            } else {
                throw new InvalidUserDataException(" Invalid data entered. Registration failed.");
            }

        } catch (InvalidUserDataException e) {
            System.err.println(e.getMessage());
        } finally {
            sc.close();
            System.out.println("Registration process completed.");
        }
    }
}
