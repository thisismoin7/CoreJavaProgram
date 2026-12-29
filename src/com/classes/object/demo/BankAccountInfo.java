package com.classes.object.demo;

public class BankAccountInfo {

    String accountHolder;
    double balance;

   
    public BankAccountInfo() {

        accountHolder = "Samay";
        balance = 25000;
    }

   
    public void display() {

        System.out.println("Account Holder Name is " + accountHolder);
        System.out.println("Account Balance is " + balance);
    }

    public static void main(String[] args) {

        BankAccountInfo b1= new BankAccountInfo();

       
        b1.display();
    }
}