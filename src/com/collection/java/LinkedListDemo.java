package com.collection.java;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedListDemo {

    public static void main(String[] args) {

        LinkedList<String> al = new LinkedList<String>();

        al.add("Amit");
        al.add("Vijay");
        al.add("Kumar");
        al.add(1, "Sachin");
        al.add("Rahul");
        al.add("Amit");
        al.add("Vijay");
        al.add("Zebra");

        System.out.println("Using Iterator to display the Elements are:");

        ListIterator<String> li = al.listIterator();

        while (li.hasNext()) {

            String str = li.next();
            System.out.println(str);

            if (str.equals("Kumar")) {
                li.add("Kunal");
            }
        }

        System.out.println("List are: " + al);

        al.offer("Sachin");
        al.offerFirst("Sumit");
        al.offerLast("Rohit");

        System.out.println("Elements are: " + al);

        al.set(1, "Kunal");
        System.out.println("Elements are: " + al);

        al.remove();
        System.out.println("Elements are removed: " + al);

        al.set(1, "Kunal");
        System.out.println("Element added: " + al);

    }
}