package Array;

import java.util.Scanner;

public class TransposeMatrix {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int matrix1[][], i, j, r, c;

        System.out.println("Enter Number of rows and cols");

        r = sc.nextInt();
        c = sc.nextInt();

        matrix1 = new int[r][c];

        System.out.println("Enter Matrix Elements");

        for (i = 0; i < r; i++) {
            for (j = 0; j < c; j++) {

                matrix1[i][j] = sc.nextInt();

            }
        }

        System.out.println("Transpose of Matrix Elements are");

        for (i = 0; i < c; i++) {
            for (j = 0; j < r; j++) {

                System.out.print(matrix1[j][i] + " ");

            }

            System.out.println();
        }

    }
}