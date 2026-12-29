package com.collection.java;

import java.util.*;

public class PriorityQueueDemo {

    public static void main(String[] args) {

        Queue a1 = new PriorityQueue();

        a1.add("Lion");
        a1.add("Tiger");
        a1.add("Elephant");

        System.out.println("The Elements in the Queue are: " + a1);

        
        System.out.println("Peek Element: " + a1.peek());

        
        System.out.println("Element: " + a1.element());

       
        System.out.println("Poll Element: " + a1.poll());
        System.out.println("After poll(): " + a1);

       
        System.out.println("Remove Element: " + a1.remove());
        System.out.println("After remove(): " + a1);

        
        a1.remove("Tiger");
        System.out.println("After remove(Object): " + a1);

        
        a1.add("Lion");
        a1.add("Tiger");
        a1.add("Elephant");

        
        System.out.println("Contains Lion: " + a1.contains("Lion"));

        
        System.out.println("Size of Queue: " + a1.size());

        
        System.out.println("Is Queue Empty: " + a1.isEmpty());

        
        a1.clear();
        System.out.println("After clear(): " + a1);

        System.out.println("Is Queue Empty: " + a1.isEmpty());
    }
}