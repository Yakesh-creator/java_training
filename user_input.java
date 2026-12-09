import java.util.Scanner;
public class user_input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Enter your age: ");
        int age = sc.nextInt();
        System.out.println("Enter your Fav Color: ");
        String favColor = sc.next();
        System.out.println("Enter your Fav Food: ");
        String favFood = sc.next();
        System.out.println(name);
        System.out.println(age);    
        System.out.println(favColor);
        System.out.println(favFood);    
        sc.close();

    }
}
