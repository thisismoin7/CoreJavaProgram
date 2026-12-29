
package com.collection.java;

import java.util.Hashtable;
import java.util.Map;

public class HashTableDemo {

    public static void main(String[] args) {

       Hashtable<Integer, String> hm =
                new Hashtable<Integer, String>();

        hm.put(2, "Lion");
        hm.put(1, "Tiger");
        hm.put(4, "Elephant");
        hm.put(3, "Monkey");

        System.out.println(hm);

        System.out.println(hm.get(2));

        System.out.println(hm.containsKey(3));

        System.out.println(hm.containsValue("Tiger"));

        System.out.println(hm.isEmpty());

        System.out.println(hm.size());

        System.out.println("Iterating HashMap");

        for (Map.Entry<Integer, String> m : hm.entrySet()) {

            System.out.println(m.getKey() + " " + m.getValue());
        }
    }
}
