import java.util.Scanner;
public class practice_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a age");
        int age = sc.nextInt();
        System.out.println("Enter a citizenship status ");
        String citizenship = sc.next();
        if(age>=18){
            System.out.println("You are eligible to vote");
            if(citizenship.equals("yes")){
                System.out.println("You are a citizen");
            }
            else{
                System.out.println("You are not a citizen");
            }
            
        }
        else{
            System.out.println("You are not eligible to vote");
        }
    }
}
