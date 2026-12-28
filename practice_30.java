import java.util.Scanner;

public class practice_30 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter account balance: ");
            double balance = sc.nextDouble();

            System.out.print("Enter withdrawal amount: ");
            double amount = sc.nextDouble();

            if (amount > balance || amount <= 0) {
                throw new IllegalArgumentException("Invalid withdrawal amount!");
            }

            double remainingBalance = balance - amount;

            System.out.println("Withdrawal successful!");
            System.out.println("Remaining balance: " + remainingBalance);

        }
        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        finally {
            sc.close();
        }
    }
}





