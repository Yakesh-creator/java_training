import java.util.Scanner;
public class practice_33 {
    static void checkage(int age) throws Exception {
        if (age < 18) {
            throw new Exception("Age must be 18 or above");
        }
        System.out.println("Eligible to vote");
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your age:");
        int age=sc.nextInt();
        try {
            checkage(age);
        } 
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
