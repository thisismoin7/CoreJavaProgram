package com.exception.demo;

public class ThrowsExample {

    void calculate() throws ArithmeticException {

        int num1 = 10;
        int num2 = 0;

        int result = num1 / num2;

        System.out.println("The Result Is " + result);
    }

    public static void main(String[] args) {

        ThrowsExample t1 = new ThrowsExample();

        try {
            t1.calculate();
        }
        catch (ArithmeticException e) {
            System.out.println("The Exception Is " + e.getMessage());
        }
    }
}