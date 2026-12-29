package Method;
import java.util.Scanner;

public class Calculator {
	static int num1,num2,result;
	static Scanner sc=new Scanner(System.in);
	
	public static void addition() {
		System.out.println("Enter the 1st Number");
		num1=sc.nextInt();
		System.out.println("Enter 2nd Number");
		num2=sc.nextInt();
		System.out.println("The Sum Is" +result);
	}
	
	public static void subtraction() {
		System.out.println("Enter the 1st Number");
		num1=sc.nextInt();
		System.out.println("Enter 2nd Number");
		num2=sc.nextInt();
		System.out.println("The Sub Is" +result);
	}
	
	public static void multiplication() {
		System.out.println("Enter the 1st Number");
		num1=sc.nextInt();
		System.out.println("Enter 2nd Number");
		num2=sc.nextInt();
		System.out.println("The Mul Is" +result);
	}
	
	public static void division() {
		System.out.println("Enter the 1st Number");
		num1=sc.nextInt();
		System.out.println("Enter 2nd Number");
		num2=sc.nextInt();
		System.out.println("The Div Is" +result);
	}

	public static void main(String[] args) {
		  Scanner sc= new Scanner(System.in);
		  int choice;
		  char ch;
		  do
		  {
			  System.out.println("Select Your Choice\n1.Addition\n2.Subtraction\n3.Multiplication\n4.Division");
			  choice=sc.nextInt();
			  switch(choice) {
			  case 1: 
				  addition();
				  break;
				  
			  case 2: 
				  subtraction();
				  break;
				  
			  case 3: 
				  multiplication();
				  break;
				  
			  case 4: 
				  division();
				  break;
				  
				  default:
					  System.out.println("Invalid Choice");
				  
			  }
			  System.out.println("Do you want to continue y/n");
			  ch=sc.next().charAt(0);
			  
			  }while(ch=='y');

	}

}
