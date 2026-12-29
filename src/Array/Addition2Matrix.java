package Array;

import java.util.Scanner;

public class Addition2Matrix {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int matrix1[][], matrix2[][], sum[][], i, j, r, c;

        System.out.println("Enter Number of rows and cols");

        r = sc.nextInt();
        c = sc.nextInt();

        matrix1 = new int[r][c];
        matrix2 = new int[r][c];
        sum = new int[r][c];

    
        System.out.println("Enter Matrix 1 Elements");

        for (i = 0; i < r; i++) {
            for (j = 0; j < c; j++) {
                matrix1[i][j] = sc.nextInt();
            }
        }

        System.out.println("Matrix 1 elements are");
        for(i=0;i<r;i++) {
        	for(j=0;j<c;j++) {
        		matrix1[i][j]=sc.nextInt();
        	}
        	System.out.println();
        }
   
        System.out.println("Enter Matrix 2 Elements");

        for (i = 0; i < r; i++) {
            for (j = 0; j < c; j++) {
                matrix2[i][j] = sc.nextInt();
            }
        }
        
        System.out.println("Matrix 1 elements are");
        for(i=0;i<r;i++) {
        	for(j=0;j<c;j++) {
        		matrix1[i][j]=sc.nextInt();
        	}
        	System.out.println();
        }


     
        for (i = 0; i < r; i++) {
            for (j = 0; j < c; j++) {
                sum[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }

        
        System.out.println("Addition of Two Matrices:");

        for (i = 0; i < r; i++) {
            for (j = 0; j < c; j++) {
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
