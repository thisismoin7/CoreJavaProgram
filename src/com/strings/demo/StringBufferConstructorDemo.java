package com.strings.demo;


public class StringBufferConstructorDemo {

	public static void main(String[] args) {
		StringBuffer sb1 = new StringBuffer();
		StringBuffer sb2 = new StringBuffer(30);
		StringBuffer sb3 = new StringBuffer("Java");
		StringBuffer sb4 = new StringBuffer("Hello World");

		System.out.println(sb1.capacity() + " " + sb1.length());
		System.out.println(sb2.capacity() + " " + sb2.length());
		System.out.println(sb3.capacity() + " " + sb3.length());
		System.out.println(sb4.capacity() + " " + sb4.length());
	}
}