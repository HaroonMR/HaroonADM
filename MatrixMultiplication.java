import java.util.Scanner;
public class MatrixMultiplication {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
       
        int[][] a = new int[3][2];
        int[][] b = new int[2][3];
        int[][] c = new int[3][3];
        System.out.println("Enter the elements of 1st matrix (3x2), row-wise:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                a[i][j] = input.nextInt();
            }
        }
        System.out.println("Enter the elements of 2nd matrix (2x3), row-wise:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                b[i][j] = input.nextInt();
            }
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 2; k++) {
                    c[i][j] += a[i][k] * b[k][j];
                }
            }
        }
       
        System.out.println("The product is:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
        input.close();
    }
}
