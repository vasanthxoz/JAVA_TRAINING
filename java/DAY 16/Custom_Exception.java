
import java.util.Scanner;

class InvalidAgeException extends java.lang.Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

public class Custom_Exception {

    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or greater");
        } else {
            System.out.println("Eligible registration");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter age:");
        int age = sc.nextInt();

        try {
            checkAge(age);
        }
        catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
        finally {
            sc.close();
        }
    }
}
