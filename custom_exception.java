import java.util.Scanner;
class InvalidMarkException extends Exception{
    InvalidMarkException(String message){
        super(message);
    }
}
public class custom_exception {
    static void checkmark(int mark) throws InvalidMarkException{
        if(mark<0 || mark>100){
            throw new InvalidMarkException("Mark must be between 0 and 100");
        }
        System.out.println("Valid Mark");
    }
    public static void main(String[] args){             
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the mark:");
        int mark=sc.nextInt();
        try{
            checkmark(mark);
        }
        catch(InvalidMarkException e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
