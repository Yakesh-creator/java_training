
    import java.util.Scanner;
public class practice_31 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the quantity of the product:");
        int price=100;
        int quantity=sc.nextInt();
        System.out.println("Prodeuct Quantity is:"+quantity);
        if(quantity <= 0){
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        else{
            System.out.println("Valid Quantity");
        }
        int total=quantity*price;
        System.out.println("Total value of the product is: " + total);
    }
}

