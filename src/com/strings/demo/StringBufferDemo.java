package com.strings.demo;


public class StringBufferDemo {

	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer("Hello");
		System.out.println("The String is " + sb);
		System.out.println(sb.length());
		System.out.println(sb.capacity());
		System.out.println(sb.reverse());
		System.out.println(sb.delete(0, 2));
		System.out.println(sb.insert(0, "Hi"));
		sb.append("Mango");
		System.out.println("The String is " + sb);
		System.out.println(sb.replace(0, 2, "Bye"));
		System.out.println(sb.charAt(0));
		System.out.println(sb.indexOf("Mango"));
		System.out.println(sb.substring(0, 8));

		sb.ensureCapacity(50);
		System.out.println(sb.capacity());
	}
}
