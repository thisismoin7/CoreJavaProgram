package com.exception.demo;

public class CustomException {
	void checkAge(int age) throws InvalidAgeException {
		if(age<18) {
			throw new InvalidAgeException("Age is not valid for both");
		}
		else {
			System.out.println("You are eligible to vote");
		}
	}

	public static void main(String[] args) {
		CustomException c1=new CustomException();
		try {
			c1.checkAge(15);
		}
catch(InvalidAgeException e) {
	System.out.println("The Exception Is" +e.getMessage());
}
	}

}
