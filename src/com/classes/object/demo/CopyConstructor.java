package com.classes.object.demo;

public class CopyConstructor {
 String accountHolder;
 double balance;
 
 public CopyConstructor(String name,double bal) {
	 accountHolder=name;
	 balance=bal;
 }
 
 public CopyConstructor(CopyConstructor b1) {
	 accountHolder=b1.accountHolder;
	 balance=b1.balance;
 }
 
 public void display() {
	 System.out.println("Account Holder Name"+ accountHolder);
	 System.out.println("Balance Is"+balance);
 }
	
	public static void main(String[] args) {
		CopyConstructor b1=new CopyConstructor("Satish",28000);
		b1.display();
		
		
		CopyConstructor b2=new CopyConstructor(b1);
		b1.display();
	}

}
