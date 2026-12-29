package com.inheritance.demo;

 class BankAccount {

	 int accountNumber = 101;
	 double balance =5000;
	 
	 void deposit(double amount) {
		 balance = balance + amount;
		 System.out.println("Amount Deposited:"+amount);
	 }
	 
	 void checkBalance() {
		 System.out.println("Balance:" +balance);
	 }
}
