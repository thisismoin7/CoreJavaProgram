package Method;

import java.util.Scanner;

class CalcInfo {

    static int num1, num2, result;

    public static void addition(int n1, int n2) {

        num1 = n1;
        num2 = n2;

        result = num1 + num2;

        System.out.println("The Sum Is " + result);
    }

    public static void subtraction(int n1, int n2) {

        num1 = n1;
        num2 = n2;

        result = num1 - num2;

        System.out.println("The Sub Is " + result);
    }

    public static void multiplication(int n1, int n2) {

        num1 = n1;
        num2 = n2;

        result = num1 * num2;

        System.out.println("The Mul Is " + result);
    }

    public static void division(int n1, int n2) {

        num1 = n1;
        num2 = n2;

        if (num2 != 0) {
            result = num1 / num2;
            System.out.println("The Div Is " + result);
        } 
        }
}
    
    public class StaticparameterizeMethod{
    	public static void main(String[] args) {
    		Scanner sc=new Scanner(System.in);
    		int choice,num1,num2;
    		char ch;
    		
    		do
    		{
    			System.out.println("Enter 1st Number");
    			num1=sc.nextInt();
    			System.out.println("Enter 2nd Number");
    			num2=sc.nextInt();
    			
    			System.out.println("Select Your Choice\n1.Addition\n2.Subtraction\n3.Multiplication\n4.Division");
    			choice=sc.nextInt();
    			switch (choice) {
    			case 1: 
    				CalcInfo.addition(num1, num2);
    				break;
    				
    			case 2:
    				CalcInfo.subtraction(num1,num2);
    				 break;
    				 
    			case 3:
    				CalcInfo.multiplication(num1,num2);
   				 break;
   				 
    			case 4:
    				CalcInfo.division(num1,num2);
   				 break;
   				 default:
   					 System.out.println("Invalid Choice");
   					 
    		}
    		System.out.println("Do you want to continue y/n");
    		ch=sc.next().charAt(0);
    		
    	}while(ch=='y');
    }
    }

