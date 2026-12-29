package com.inheritance.demo;

public class SingleInheritance {

	public static void main(String[] args) {
		PremiumSavingsAccount obj= new PremiumSavingsAccount();
		obj.deposit(4000);
		obj.checkBalance();
		obj.calculateIntrest()	;
		}

}