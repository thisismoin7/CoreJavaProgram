package com.collection.java;

import java.util.Arrays;
import java.util.Stack;

public class StackHw {

    public static void main(String[] args) {

        Stack al = new Stack<>();

   
        al.add("Apple");
        al.addElement("Banana");
        al.push("Orange");
        al.push("Grapes");
        System.out.println(al);

        al.add(1, "Mango");
        System.out.println("add(index): " + al);

        Stack s2 = new Stack<>();
        s2.add("Kiwi");
        s2.add("Papaya");

        al.addAll(s2);
        System.out.println("addAll: " + al);

        al.addAll(2, s2);
        System.out.println("addAll(index): " + al);

        al.insertElementAt("Pineapple", 1);
        System.out.println("insertElementAt: " + al);

        al.add(2, "Guava");
        System.out.println("add(index): " + al);

        // VECTOR UPDATE METHODS
        al.set(0, "Strawberry");
        System.out.println("set: " + al);

        al.setElementAt("Cherry", 1);
        System.out.println("setElementAt: " + al);

        // VECTOR ACCESS METHODS
        System.out.println("get: " + al.get(0));
        System.out.println("elementAt: " + al.elementAt(1));
        System.out.println("firstElement: " + al.firstElement());
        System.out.println("lastElement: " + al.lastElement());
        System.out.println("toArray: " + Arrays.toString(al.toArray()));

        // VECTOR SEARCH METHODS
        System.out.println("contains: " + al.contains("Mango"));
        System.out.println("indexOf: " + al.indexOf("Mango"));
        System.out.println("lastIndexOf: " + al.lastIndexOf("Kiwi"));
        System.out.println("containsAll: " + al.containsAll(s2));

        // VECTOR SIZE AND CAPACITY
        System.out.println("size: " + al.size());
        System.out.println("capacity: " + al.capacity());
        System.out.println("isEmpty: " + al.isEmpty());

        al.ensureCapacity(20);
        System.out.println("ensureCapacity: " + al.capacity());

        al.trimToSize();
        System.out.println("trimToSize: " + al.capacity());

        // VECTOR REMOVE METHODS
        System.out.println("----- REMOVE METHODS -----");

        al.remove(0);
        System.out.println("remove(index): " + al);

        al.remove("Kiwi");
        System.out.println("remove(object): " + al);

        al.removeElement("Papaya");
        System.out.println("removeElement: " + al);

        al.removeElementAt(0);
        System.out.println("removeElementAt: " + al);

        al.removeAll(s2);
        System.out.println("removeAll: " + al);

        al.retainAll(s2);
        System.out.println("retainAll: " + al);

        al.removeAllElements();
        System.out.println("removeAllElements: " + al);

        // STACK METHODS
        System.out.println("----- STACK METHODS -----");

        al.push("Apple");
        al.push("Banana");
        al.push("Orange");
        System.out.println("push: " + al);

        System.out.println("peek: " + al.peek());
        System.out.println("pop: " + al.pop());
        System.out.println("After pop: " + al);

        System.out.println("search: " + al.search("Apple"));
        System.out.println("empty: " + al.empty());

        // CLEAR
        al.clear();
        System.out.println("clear: " + al);
        System.out.println("isEmpty: " + al.isEmpty());
    }
}