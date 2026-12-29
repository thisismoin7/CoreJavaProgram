package com.inheritance.demo;

public class SavingAccount extends BankAccount {
	
	void calculateIntrest() {
		double intrest=balance *0.05;
		System.out.println("Intrest: "+intrest);
	}
	
	}
