package Array;

import java.util.Scanner;

public class MultiplicationMatrix {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int matrix1[][], matrix2[][], sum[][];
        int r1, c1, r2, c2;
        int i, j, k;

        System.out.println("Enter Number of rows and cols of Matrix 1");

        r1 = sc.nextInt();
        c1 = sc.nextInt();

        System.out.println("Enter Number of rows and cols of Matrix 2");

        r2 = sc.nextInt();
        c2 = sc.nextInt();

        if (c1 != r2) {
            System.out.println("Matrix Multiplication Not Possible");
            return;
        }

        matrix1 = new int[r1][c1];
        matrix2 = new int[r2][c2];
        sum = new int[r1][c2];

        // Accept Matrix 1

        System.out.println("Enter Matrix 1 Elements");

        for (i = 0; i < r1; i++) {
            for (j = 0; j < c1; j++) {
                matrix1[i][j] = sc.nextInt();
            }
        }

        // Accept Matrix 2

        System.out.println("Enter Matrix 2 Elements");

        for (i = 0; i < r2; i++) {
            for (j = 0; j < c2; j++) {
                matrix2[i][j] = sc.nextInt();
            }
        }

        // Matrix Multiplication

        for (i = 0; i < r1; i++) {
            for (j = 0; j < c2; j++) {

                for (k = 0; k < c1; k++) {

                    sum[i][j] = sum[i][j] + matrix1[i][k] * matrix2[k][j];

                }
            }
        }

        // Display Result

        System.out.println("Multiplication of Two Matrices");

        for (i = 0; i < r1; i++) {
            for (j = 0; j < c2; j++) {

                System.out.print(sum[i][j] + "\t");

            }

            System.out.println();
        }

    }
}