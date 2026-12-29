package com.strings.demo;

public class StringsExample1 {

    public static void main(String[] args) {

        String name = "Hello ";

        name = name.concat("World");

        System.out.println(name);
        System.out.println(name.length());
        System.out.println(name.charAt(6));
        System.out.println(name.indexOf("W"));
        System.out.println(name.substring(6));
        System.out.println(name.substring(0, 5));
        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());
        System.out.println(name.replace("World", "Java"));
        System.out.println(name.startsWith("Hello"));
        System.out.println(name.endsWith("Java"));
        System.out.println(name.equals("Hello World!"));
        System.out.println(name.equalsIgnoreCase("hello world"));
        System.out.println(name.trim());
        System.out.println(name.isEmpty());
        System.out.println(name.split(" ")[0]);

    }
}
