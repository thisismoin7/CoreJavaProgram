package com.collection.java;

import java.util.Hashtable;

public class ConcurrentHashMapDemo {

    public static void main(String[] args) {

        Hashtable<Integer, String> hm =
                new Hashtable<Integer, String>();

        hm.put(2, "Lion");
        hm.put(1, "Tiger");
        hm.put(4, "Elephant");
        hm.put(3, "Monkey");

        System.out.println(hm);

        hm.putIfAbsent(5, "Dog");

        System.out.println(hm);
    }
}