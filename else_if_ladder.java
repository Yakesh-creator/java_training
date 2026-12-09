import java.util.Scanner;
public class else_if_ladder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your mark:");
        int mark = sc.nextInt();
        if(mark>=90){
            System.out.println("You got A grade");
        } else if(mark>=80){
            System.out.println("You got B grade");
        } else if(mark>=70){
            System.out.println("You got C grade");
        } else if(mark>=60){
            System.out.println("You got D grade");
        } else {
            System.out.println("You are fail");
        }
        sc.close();
    } 
    
}
