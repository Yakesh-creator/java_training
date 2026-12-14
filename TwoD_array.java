import java.util.Scanner;

public class TwoD_array {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rows, cols;

        // Get rows and columns
        System.out.print("Enter number of rows: ");
        rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        cols = sc.nextInt();

        // Declare 2D array
        int[][] arr = new int[rows][cols];

        // Get array elements
        System.out.println("Enter array elements:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        // Print 2D array
        System.out.println("2D Array:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
