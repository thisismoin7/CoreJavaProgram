package com.exception.demo;

public class Exceptiondemo1 {

	public static void main(String[] args) {
		int num1= 10;
		int num2 =0;
		int result = 0;
		try
		{
			 result = num1/num2;
			System.out.println("Result: "+result);
		}
		catch(ArithmeticException e) {
			System.out.println("The exception is "+e.getMessage());
		}
	}

}