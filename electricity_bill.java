import java.util.Scanner;
public class electricity_bill {
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter units consumed:");
    int units = sc.nextInt();
    double billAmount; 
    if (units < 0) {
        System.out.println("Invalid input. Units cannot be negative.");
    } else if (units <= 100) {
        billAmount = units * 1.5;
        System.out.println("Electricity Bill Amount: " + billAmount);
    } else if (units <= 200) {
        billAmount = units * 2.5;
        System.out.println("Electricity Bill Amount: " + billAmount);
    } else {
        billAmount = units * 5;
        System.out.println("Electricity Bill Amount: " + billAmount);
    }
    sc.close();
}
}