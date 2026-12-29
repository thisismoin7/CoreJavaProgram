package com.strings.demo;

public class StringBuilderDemo {

	public static void main(String[] args) {

		// 1. append(): adds data at the end
		System.out.println("----- append() -----");
		StringBuilder sb1 = new StringBuilder("Hello");
		sb1.append(" Java");   // String
		sb1.append(' ');       // char
		sb1.append(21);        // int
		sb1.append(' ');
		sb1.append(true);      // boolean
		System.out.println(sb1);

		// 2. insert(offset, data): adds data at a given position
		System.out.println("----- insert() -----");
		StringBuilder sb2 = new StringBuilder("Hello World");
		sb2.insert(6, "Java ");
		System.out.println(sb2);
		sb2.insert(0, "Hi! ");
		System.out.println(sb2);
		sb2.insert(sb2.length(), '.');
		System.out.println(sb2);

		// 3. replace(start, end, String): end index is not included
		System.out.println("----- replace() -----");
		StringBuilder sb3 = new StringBuilder("I like Python");
		sb3.replace(7, 13, "Java");
		System.out.println(sb3);

		// 4. delete(start, end) and deleteCharAt(index)
		System.out.println("----- delete() -----");
		StringBuilder sb4 = new StringBuilder("Hello Java World");
		sb4.delete(5, 10);     // removes index 5 to 9
		System.out.println(sb4);
		sb4.deleteCharAt(0);   // removes one character
		System.out.println(sb4);

		// 5. reverse(): reverses the characters
		System.out.println("----- reverse() -----");
		StringBuilder sb5 = new StringBuilder("Java");
		sb5.reverse();
		System.out.println(sb5);

		// 6. Other useful methods
		System.out.println("----- Other Methods -----");
		StringBuilder sb6 = new StringBuilder("banana");
		System.out.println(sb6.length());
		System.out.println(sb6.capacity());
		System.out.println(sb6.charAt(0));
		System.out.println(sb6.indexOf("a"));
		System.out.println(sb6.lastIndexOf("a"));
		System.out.println(sb6.substring(2));    // from index 2 to the end
		System.out.println(sb6.substring(1, 4)); // index 1 to 3
		sb6.setCharAt(0, 'B');
		System.out.println(sb6);
		sb6.setLength(3);                        // keeps the first 3 characters
		System.out.println(sb6);
		String result = sb6.toString();          // StringBuilder to String
		System.out.println(result);

		// 7. ensureCapacity()
		System.out.println("----- ensureCapacity() -----");
		StringBuilder sb7 = new StringBuilder();
		System.out.println(sb7.capacity());
		sb7.ensureCapacity(10);
		System.out.println(sb7.capacity());
		sb7.ensureCapacity(20);
		System.out.println(sb7.capacity());
		sb7.ensureCapacity(100);
		System.out.println(sb7.capacity());
	}
}