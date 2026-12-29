package com.collection.java;

import java.util.Arrays;
import java.util.Vector;

public class VectorHw {

    public static void main(String[] args) {

        Vector al = new Vector<>();
        al.add("Apple");
        al.addElement("Banana");
        al.add("Orange");
        al.add("Grapes");
        System.out.println(al);

        al.add(1, "Mango");
        System.out.println("add(index): " + al);

        Vector v2 = new Vector<>();
        v2.add("Kiwi");
        v2.add("Papaya");

        al.addAll(v2);
        System.out.println("addAll: " + al);

        al.addAll(2, v2);
        System.out.println("addAll(index): " + al);

        al.insertElementAt("Pineapple", 1);
        System.out.println("insertElementAt: " + al);

        al.add(2, "Guava");
        System.out.println("add(index): " + al);

        al.set(0, "Strawberry");
        System.out.println("set: " + al);

        al.setElementAt("Cherry", 1);
        System.out.println("setElementAt: " + al);

        al.setSize(12);
        System.out.println("setSize: " + al);

        System.out.println("get: " + al.get(0));
        System.out.println("elementAt: " + al.elementAt(1));
        System.out.println("firstElement: " + al.firstElement());
        System.out.println("lastElement: " + al.lastElement());
        System.out.println("toArray: " + Arrays.toString(al.toArray()));

        System.out.println("contains: " + al.contains("Mango"));
        System.out.println("indexOf: " + al.indexOf("Mango"));
        System.out.println("lastIndexOf: " + al.lastIndexOf("Kiwi"));
        System.out.println("containsAll: " + al.containsAll(v2));

        System.out.println("size: " + al.size());
        System.out.println("capacity: " + al.capacity());
        System.out.println("isEmpty: " + al.isEmpty());

        al.ensureCapacity(20);
        System.out.println("ensureCapacity: " + al.capacity());

        al.trimToSize();
        System.out.println("trimToSize: " + al.capacity());

        System.out.println("----- REMOVE METHODS -----");

        al.remove(0);
        System.out.println("remove(index): " + al);

        al.remove("Kiwi");
        System.out.println("remove(object): " + al);

        al.removeElement("Papaya");
        System.out.println("removeElement: " + al);

        al.removeElementAt(0);
        System.out.println("removeElementAt: " + al);

        al.removeAll(v2);
        System.out.println("removeAll: " + al);

        al.retainAll(v2);
        System.out.println("retainAll: " + al);

        al.removeAllElements();
        System.out.println("removeAllElements: " + al);

        al.add("Apple");
        al.add("Banana");

        al.clear();
        System.out.println("clear: " + al);
        System.out.println("isEmpty: " + al.isEmpty());
    }
}