package com.exception.demo;

public class WithdrawException {
	
void checkAmount(int amount) throws InvalidAmount{
	
	if(amount<0) {
		throw new InvalidAmount("Amount cant be negative");
	}
	 else if (amount <500) {
		throw new InvalidAmount("Insufficient Amount");
	}
	else if(amount<0) {
		throw new InvalidAmount("Amount cant be negative");
	}
	
	else {
		System.out.println("Sufficient amount");
	}
}
	public static void main(String[] args) {
	  WithdrawException w1= new WithdrawException();
	  WithdrawException w2= new WithdrawException();
	  try {
		  w1.checkAmount(2000);
		  w2.checkAmount(-45);
	  }
	  catch(InvalidAmount e) {
		  System.out.println("The Exception Is" +e.getMessage());
	  }
	}

}
