import java.util.ArrayList;
import java.util.Scanner;

public class practice_37  {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> salaries = new ArrayList<>();

        // Get 5 salaries from the user
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter salary " + (i + 1) + ": ");
            int salary = sc.nextInt();
            salaries.add(salary);
        }

        // Display all salaries
        System.out.println("Employee salaries: " + salaries);

        // Display number of salaries
        System.out.println("Number of salaries: " + salaries.size());

        // Check whether salary 25000 exists
        if (salaries.contains(25000)) {
            System.out.println("Salary 25000 exists");
        } else {
            System.out.println("Salary 25000 does not exist");
        }

        // Update one salary
        System.out.print("Enter index to update (0-4): ");
        int index = sc.nextInt();

        if (index >= 0 && index < salaries.size()) {
            System.out.print("Enter new salary: ");
            int newSalary = sc.nextInt();

            salaries.set(index, newSalary);
            System.out.println("Updated salaries: " + salaries);
        } else {
            System.out.println("Invalid index");
        }

        sc.close();
    }
}