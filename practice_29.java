 import java.util.Scanner;
public class practice_29 {
   

 
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            double salary = 0;
            double bonus = 0;

            try {
                System.out.print("Enter basic salary: ");
                salary = sc.nextDouble();

                System.out.print("Enter bonus: ");
                bonus = sc.nextDouble();
            }
            catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input! Please enter numbers only.");
                return;
            }

            if (salary < 0 || bonus < 0) {
                throw new IllegalArgumentException("Salary and bonus cannot be negative");
            }

            double finalSalary = salary + bonus;

            System.out.println("Basic Salary: " + salary);
            System.out.println("Bonus: " + bonus);
            System.out.println("Final Salary: " + finalSalary);

        }
        catch (Exception e) {
            System.out.println("Invalid employee details: " + e.getMessage());
        }

        finally {
            sc.close();
        }
    }
}
    

