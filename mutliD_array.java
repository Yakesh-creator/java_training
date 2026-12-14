
public class mutliD_array {

    public static void main(String[] args) {

        int[][][] arr = {
            {
                {10, 20},
                {30, 40},
                {50, 60}
            },
            {
                {70, 80},
                {90, 100},
                {110, 120}
            },
            {
                {130, 140},
                {150, 160},
                {170, 180}
            }
        };

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 2; k++) {
                    System.out.print(arr[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }
}
