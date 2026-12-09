import java.util.Scanner;
public class practice_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number 1");
        int a = sc.nextInt();
        System.out.println("Enter a number 2");
        int b = sc.nextInt();
        if(a>b){
            System.out.println("The number 1 is greater than number 2" );
        }
        else{
            System.out.println("The number 2 is greater than number 1");
        }
        sc.close();
    }
    
}
