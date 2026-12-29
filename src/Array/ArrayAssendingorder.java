package Array;

import java.util.Scanner;

public class ArrayAssendingorder {

    static int num, arr[], i, j;

    static Scanner sc = new Scanner(System.in);

    public static void accept() {

        System.out.println("Enter How many elements you want:");
        num = sc.nextInt();

        arr = new int[num];

        System.out.println("Enter Number of Elements:");

        for (i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int temp;

        // Sorting in ascending order
        for (i = 0; i < arr.length; i++) {

            for (j = i + 1; j < arr.length; j++) {

                if (arr[i] > arr[j]) {

                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;

                }
            }
        }

        System.out.println("Array Elements in Ascending Order:");

        for (i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    public static void main(String[] args) {

        accept();

    }
}
