package com.classes.object.demo;

public class PrivateConstructor {
 String accountHolder;
 double balance;
 
 private PrivateConstructor(String name,double bal) {
	 accountHolder=name;
	 balance=bal;
 }
 
 public  static PrivateConstructor createAccount(String name, double bal) {
	return new PrivateConstructor(name,bal);
 }
 
 public void display() {
	 System.out.println("Account Holder Name"+ accountHolder);
	 System.out.println("Balance Is"+balance);
 }
	
	public static void main(String[] args) {
		PrivateConstructor b1=PrivateConstructor.createAccount("Moin",200000);
		b1.display();
	}

}
