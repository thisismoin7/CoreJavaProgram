package com.poly.demo;

public class MethodOverriding {

	public static void main(String[] args) {
		 Bank b;
		 
		 b=new SBI();
		 System.out.println("SBI Rate of Interest Is"+b.getRateOfInterest()+"%");
		 
		 b=new ICIC();
		 System.out.println("ICIC Rate of Interest Is" +b.getRateOfInterest()+"%");
		 
		 
		 b=new IDBI();
		 System.out.println("IDBIte of Interest Is" +b.getRateOfInterest()+"%");

		 
		 

	}

}
