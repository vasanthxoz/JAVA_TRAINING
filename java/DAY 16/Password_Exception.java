import java.util.Scanner;
public class Password_Exception {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the password: ");
        String password =sc. nextLine();

        if(password.length() < 8){
            throw new IllegalArgumentException("Password must contain more than 8 characters");
        }
        System.out.println("Password accepted");

    }
}
