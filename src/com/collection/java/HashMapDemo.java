package com.collection.java;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {

    public static void main(String[] args) {

        HashMap<Integer, String> hm = new HashMap<Integer, String>();

        hm.put(1, "Lion");
        hm.put(2, "Tiger");
        hm.put(3, "Elephant");
        hm.put(4, "Monkey");

        Set<Map.Entry<Integer, String>> s1 = hm.entrySet();

        Iterator<Map.Entry<Integer, String>> it = s1.iterator();

        while (it.hasNext()) {

            Map.Entry<Integer, String> m = it.next();

            System.out.println(m.getKey() + " " + m.getValue());
        }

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
