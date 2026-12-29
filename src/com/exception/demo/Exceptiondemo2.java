package com.exception.demo;



public class Exceptiondemo2 {
	public static void main(String[] args) {
		int arr[] = {0,0};
		int num1 = 10;
		int result = 0;
		try {
			result = num1/arr[1];
			System.out.println("The result: "+result);
		}
		catch(ArithmeticException e) {
			System.out.println("Exception is:  "+e.getMessage());
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Exception is: "+e.getMessage());
		}
		finally {
			System.out.println("THE finally Block result is: "+result);
		}
	}
}
