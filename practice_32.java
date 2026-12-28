import java.util.Scanner;

public class practice_32 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the password:");
        String password = sc.nextLine();

        if (password.length() < 8) {
            throw new IllegalArgumentException(
                "Password must be at least 8 characters long"
            );
        } 
        else {
            System.out.println("Valid Password");
        }

        sc.close();
    }
}