package com.exception.demo;

public class ThrowExample {

	public static void main(String[] args) {
		int year=2024;
		try
		{
		if(year%4!=0) {
			throw new ArithmeticException("It is not a leap year");
		}
		else {
			System.out.println("It is a leap Year");
		}

	} 
		catch(ArithmeticException e){
			System.out.println("The Exception Is "+e.getMessage());
		}
		
	}

	
}
