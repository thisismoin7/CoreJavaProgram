package Method;

import java.util.Scanner;

class Circle {

    static double pi = 3.14;
    static double areaOfCircle = 0.0;

    public static void area(int radius) {

        areaOfCircle = pi * radius * radius;

        System.out.println("Area of Circle Is " + areaOfCircle);
    }
}

public class ParameterizeCircle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Radius:");

        int radius = sc.nextInt();

        Circle.area(radius);

        sc.close();
    }
}