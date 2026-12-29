package com.strings.demo;


public class StringBuilderShortDemo {

	public static void main(String[] args) {
		StringBuilder sb = new StringBuilder("Hello");

		sb.append(" World");
		System.out.println("append: " + sb);

		sb.insert(6, "Java ");
		System.out.println("insert: " + sb);

		sb.replace(0, 5, "Hi");
		System.out.println("replace: " + sb);

		sb.delete(0, 3);
		System.out.println("delete: " + sb);

		sb.reverse();
		System.out.println("reverse: " + sb);
	}
}