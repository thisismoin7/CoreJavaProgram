package com.classes.object.demo;

public class ParameterizedConstructor {

    String accountHolder;
    double balance;

    // Parameterized Constructor
    public ParameterizedConstructor(String accountHolder, double balance) {

        this.accountHolder = accountHolder;
        this.balance = balance;

    }

    public void display() {

        System.out.println("Account Holder Name is " + accountHolder);
        System.out.println("Account Balance is " + balance);

    }

    public static void main(String[] args) {

        ParameterizedConstructor b1 = new ParameterizedConstructor("Satish", 2500);

        b1.display();
    }
}