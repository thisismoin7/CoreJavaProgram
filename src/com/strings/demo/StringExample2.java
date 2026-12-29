package com.strings.demo;

public class StringExample2 {

	public static void main(String[] args) {
		String str1="prasad";
		String str2=new String("PRASAD");
		
		if (str1==str2) {
			System.out.println("Both Strings are same");
		}
		else {
			System.out.println("Both Strings are not same");
		}
		
		if(str1.equals(str2)){                                       // new String se compare karta hai lekin same hona chaiye capital nai toh small
		System.out.println("Both Strings Are Same");	
		}
		else {
			System.out.println("Both Strings are not same");
		}
		
		if(str1.equalsIgnoreCase(str2)) {                        // capital ya small letter rahega toh bhi chalega 
			System.out.println("Both string Are Same");
		}
		else {
			System.out.println("Both Strings Are not Same");
		}
		
		 String s1 = "Moin";
		 String s2= "prasad";
		 System.out.println(s2.compareTo(s1));
		 
		 Object age = null;
		 System.out.format("%d", age);
		 String str11=String.format("%d", 1000);
		 System.out.println(str11);
		 System.out.println("Hello\bWorld");
	}

}
