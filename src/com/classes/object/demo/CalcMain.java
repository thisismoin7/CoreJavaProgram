package com.classes.object.demo;
import java.util.Scanner;

public class CalcMain {
	Scanner sc=new Scanner(System.in);
	int x,y,choice;
	Calcinfo c1=new Calcinfo();
	
	public void task() {
		System.out.println("Enter 1st Number");
		x=sc.nextInt();
		
		System.out.println("Enter 2st Number");
		y =sc.nextInt();
		
		System.out.println("Select Your Choice\n1.Addition\n2.Subtraction\n3.Multiplication\n2.Division");
		choice=sc.nextInt();
	
		switch(choice) {
		case 1:
			System.out.println("The Sum Is"+c1.add(x, y));
			break;
			
		case 2:
			System.out.println("The Sub Is"+c1.sub(x, y));
			break;
			
		case 3:
			System.out.println("The Mul Is"+c1.mul(x, y));
			break;
			
		case 4:
			System.out.println("The Div Is"+c1.div(x, y));
			break;
			
			default: 
				System.out.println("Invalid Choice!!!");
		}
	}

	public static void main(String[] args) {
		CalcMain m1=new CalcMain();
		m1.task();

	}

}
