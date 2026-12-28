import java.util.Scanner;

// Custom Exception
class InvalidMarksException extends Exception {

    InvalidMarksException(String message) {
        super(message);
    }
}

public class practice_35{

    static void checkMarks(int marks) throws InvalidMarksException {

        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Invalid marks entered");
        }

        if (marks >= 40) {
            System.out.println("Student Passed");
        } else {
            System.out.println("Student Failed");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student marks: ");
        int marks = sc.nextInt();

        try {
            checkMarks(marks);
        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}