
import java.util.Scanner;

public class practice_11 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Purchase Amount:");
        double purchaseAmount = sc.nextDouble();

        System.out.println("Enter the Membership Type (P for Premium, R for Regular):");
        char membershipType = sc.next().charAt(0);

        if (purchaseAmount > 5000) {

            if (membershipType == 'P') {

                double discount = purchaseAmount * 0.2;
                double finalAmount = purchaseAmount - discount;

                System.out.println( finalAmount);

            } else {

                if (membershipType == 'R') {

                    double discount = purchaseAmount * 0.1;
                    double finalAmount = purchaseAmount - discount;

                    
                    System.out.println( finalAmount);

                } else {
                    System.out.println("Invalid membership type");
                }
            }

        } else {
            
            System.out.println( purchaseAmount);
        }

        sc.close();
    }
}
