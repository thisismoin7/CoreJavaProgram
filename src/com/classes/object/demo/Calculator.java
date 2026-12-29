package com.classes.object.demo;

public class Calculator {
  int n1 , n2,sums=0;
  public void add() {
	  n1=10;
	  n2=20;
	  sums=n1+n2;
	  System.out.println("Th sum IS "+sums);
	  }
	public static void main(String[] args) {
	Calculator c1=new Calculator();
	c1.add();

	}

}
