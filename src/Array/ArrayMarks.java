package Array;

import java.util.Scanner;

public class ArrayMarks {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] marks = new int[5];
        int sum = 0;
        double percentage, average;

       
        System.out.println("Enter marks of 5 subjects:");

        for (int i = 0; i < marks.length; i++) {
            System.out.println("Enter marks of subject " + (i + 1));
            marks[i] = sc.nextInt();

            sum = sum + marks[i];
        }

       
        percentage = (sum / 500.0) * 100;
        average = sum / 5.0;

       
        System.out.println("\n----- Student Result -----");

        for (int i = 0; i < marks.length; i++) {
            System.out.println("Subject " + (i + 1) + " Marks: " + marks[i]);
        }

        System.out.println("Total Marks: " + sum);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Average: " + average);

        sc.close();
    }
}