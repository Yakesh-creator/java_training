import java.util.Scanner;
public  class nested_if_condition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your mark");
        int mark = sc.nextInt();
        if(mark>=40){
            System.out.println("You are pass");
            if(mark>=60){
                System.out.println("You are pass with first class");
            }
            else{
                System.out.println("You are pass with second class");
            }
        }
        else{
            System.out.println("You are fail");
        }
    }
    
}
