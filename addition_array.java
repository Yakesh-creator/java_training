
import java.util.Scanner;

public class addition_array {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the no of rows:");
        int row = sc.nextInt();

        System.out.println("Enter the no of columns:");
        int column = sc.nextInt();

        int[][] A = new int[row][column];
        int[][] B = new int[row][column];
        int[][] C = new int[row][column];

        System.out.println("Enter the values for matrix A:");
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < column; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter the values for matrix B:");
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < column; j++) {
                B[i][j] = sc.nextInt();
            }
        }

        System.out.println("The result matrix is:");

        for(int i = 0; i < row; i++) {
            for(int j = 0; j < column; j++) {
                C[i][j] = A[i][j] + B[i][j];
            }
        }

        for(int i = 0; i < row; i++) {
            for(int j = 0; j < column; j++) {
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
