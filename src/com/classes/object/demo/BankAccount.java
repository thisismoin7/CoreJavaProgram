package com.classes.object.demo;

public class BankAccount {

    String accountHolder;
    double balance;

    // Method to set default values
    public void setDefault() {

        accountHolder = "Samay";
        balance = 25000;
    }

    // Method to display account details
    public void display() {

        System.out.println("Account Holder Name is " + accountHolder);
        System.out.println("Account Balance is " + balance);
    }

    public static void main(String[] args) {

        BankAccount b1 = new BankAccount();

        b1.setDefault();
        b1.display();
    }
}