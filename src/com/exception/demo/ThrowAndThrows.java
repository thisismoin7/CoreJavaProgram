package com.exception.demo;

public class ThrowAndThrows {
static void check(int age)throws Exception{
	if(age<18)
		throw new Exception("Not eligible");
}
	public static void main(String[] args) {
		try {
			check(16);
			
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}

	}

}
